package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceLogService {
    
    @Autowired
    private AttendanceLogRepository repository;
    
    public AttendanceLog checkIn(String employeeCode) {
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        
        AttendanceLog log = new AttendanceLog();
        log.setEmployeeCode(employeeCode);
        log.setDate(today);
        log.setCheckInTime(now);
        
        return repository.save(log);
    }
    
    public AttendanceLog checkOut(String employeeCode) {
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        
        List<AttendanceLog> todayLogs = repository.findByEmployeeCodeAndDate(employeeCode, today);
        
        if (!todayLogs.isEmpty()) {
            AttendanceLog log = todayLogs.get(0);
            log.setCheckOutTime(now);
            return repository.save(log);
        }
        
        // If no check-in found, create new record with check-out only
        AttendanceLog log = new AttendanceLog();
        log.setEmployeeCode(employeeCode);
        log.setDate(today);
        log.setCheckOutTime(now);
        return repository.save(log);
    }
    
    public AttendanceLog save(AttendanceLog log) {
        return repository.save(log);
    }
    
    public Optional<AttendanceLog> findById(Long id) {
        return repository.findById(id);
    }
    
    public List<AttendanceLog> findAll() {
        return repository.findAll();
    }
    
    public AttendanceLog update(Long id, AttendanceLog log) {
        log.setId(id);
        return repository.save(log);
    }
}
