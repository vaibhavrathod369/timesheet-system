package com.example.timesheet_system.controller;

import com.example.timesheet_system.model.Timesheet;
import com.example.timesheet_system.service.TimesheetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timesheets")
public class TimesheetController {
    private final TimesheetService service;

    public TimesheetController(TimesheetService service) {
        this.service = service;
    }

    @PostMapping("/{empId}/{projectId}")
    public Timesheet logHours(@PathVariable Long empId, @PathVariable Long projectId, @RequestBody Timesheet t) {
        return service.logHours(empId, projectId, t);
    }

    @GetMapping
    public List<Timesheet> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}/approve")
    public Timesheet approve(@PathVariable Long id) {
        return service.approveTimesheet(id);
    }

    @GetMapping("/billing/{projectId}")
    public double calculateBilling(@PathVariable Long projectId) {
        return service.calculateBilling(projectId);
    }
}

