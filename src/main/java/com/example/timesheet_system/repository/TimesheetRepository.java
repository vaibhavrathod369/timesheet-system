package com.example.timesheet_system.repository;

import com.example.timesheet_system.model.Timesheet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TimesheetRepository extends JpaRepository<Timesheet, Long> {
    List<Timesheet> findByStatus(String status);
    List<Timesheet> findByProjectId(Long projectId);
}
