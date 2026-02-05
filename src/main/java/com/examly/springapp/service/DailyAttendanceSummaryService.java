package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DailyAttendanceSummaryService {
    
    @Autowired
    private DailyAttendanceSummaryRepository repository;
    
    public Page<DailyAttendanceSummary> getSummaryByEmployeeCodeAndDateRange(String employeeCode, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        return repository.findByEmployeeCodeAndDateBetween(employeeCode, startDate, endDate, pageable);
    }
    
    public DailyAttendanceSummary save(DailyAttendanceSummary summary) {
        return repository.save(summary);
    }
    
    public List<DailyAttendanceSummary> findAll() {
        return repository.findAll();
    }
    
    public Optional<DailyAttendanceSummary> findById(Long id) {
        return repository.findById(id);
    }
    
    public DailyAttendanceSummary update(Long id, DailyAttendanceSummary summary) {
        summary.setId(id);
        return repository.save(summary);
    }
    
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
