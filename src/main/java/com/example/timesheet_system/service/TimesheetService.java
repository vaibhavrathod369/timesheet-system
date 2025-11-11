package com.example.timesheet_system.service;

import com.example.timesheet_system.model.Employee;
import com.example.timesheet_system.model.Project;
import com.example.timesheet_system.model.Timesheet;
import com.example.timesheet_system.repository.EmployeeRepository;
import com.example.timesheet_system.repository.ProjectRepository;
import com.example.timesheet_system.repository.TimesheetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TimesheetService {

    private final TimesheetRepository timesheetRepo;
    private final EmployeeRepository employeeRepo;
    private final ProjectRepository projectRepo;

    public TimesheetService(TimesheetRepository timesheetRepo, EmployeeRepository employeeRepo, ProjectRepository projectRepo) {
        this.timesheetRepo = timesheetRepo;
        this.employeeRepo = employeeRepo;
        this.projectRepo = projectRepo;
    }

    public Timesheet logHours(Long empId, Long projectId, Timesheet sheet) {
        Employee emp = employeeRepo.findById(empId).orElseThrow();
        Project proj = projectRepo.findById(projectId).orElseThrow();
        sheet.setEmployee(emp);
        sheet.setProject(proj);
        sheet.setStatus("PENDING");
        return timesheetRepo.save(sheet);
    }

    public List<Timesheet> getAll() {
        return timesheetRepo.findAll();
    }

    public Timesheet approveTimesheet(Long id) {
        Timesheet t = timesheetRepo.findById(id).orElseThrow();
        t.setStatus("APPROVED");
        return timesheetRepo.save(t);
    }

    public double calculateBilling(Long projectId) {
        List<Timesheet> approved = timesheetRepo.findByProjectId(projectId)
                .stream()
                .filter(t -> "APPROVED".equals(t.getStatus()))
                .toList();
        Project project = projectRepo.findById(projectId).orElseThrow();
        return approved.stream()
                .mapToDouble(t -> t.getHoursWorked() * project.getHourlyRate())
                .sum();
    }
}
