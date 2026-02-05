package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService service;

    @GetMapping
    public List<DailyAttendanceSummary> getAllSummaries() {
        return service.findAll();
    }
    
    @PostMapping("/create")
    public DailyAttendanceSummary createSummary(@RequestBody DailyAttendanceSummary summary) {
        return service.save(summary);
    }
    
    @GetMapping("/{id}")
    public DailyAttendanceSummary getSummary(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }
    
    @PutMapping("/{id}")
    public DailyAttendanceSummary updateSummary(@PathVariable Long id, @RequestBody DailyAttendanceSummary summary) {
        return service.update(id, summary);
    }
    
    @DeleteMapping("/{id}")
    public String deleteSummary(@PathVariable Long id) {
        service.deleteById(id);
        return "Summary deleted successfully";
    }
    
    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getSummaryByEmployeeId(@PathVariable Long id, 
                                                              @RequestParam(defaultValue = "0") int page, 
                                                              @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return service.getSummaryByEmployeeCodeAndDateRange("EMP" + String.format("%03d", id), 
                                                           LocalDate.of(2025, 1, 1), 
                                                           LocalDate.of(2025, 12, 31), 
                                                           pageable);
    }
    
    @GetMapping("/employee/code/{employeeCode}")
    public Page<DailyAttendanceSummary> getSummaryByEmployeeCodeAndDateRange(
            @PathVariable String employeeCode,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        
        return service.getSummaryByEmployeeCodeAndDateRange(employeeCode, start, end, pageable);
    }
}
