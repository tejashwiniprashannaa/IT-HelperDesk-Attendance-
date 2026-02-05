package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.repository.AttendanceRecordRepository;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceRecordService {
    
    @Autowired
    private AttendanceRecordRepository repository;
    
    public AttendanceRecord save(AttendanceRecord record) {
        return repository.save(record);
    }
    
    public Optional<AttendanceRecord> findById(Long id) {
        return repository.findById(id);
    }
    
    public List<AttendanceRecord> findAll() {
        return repository.findAll();
    }
    
    public AttendanceRecord update(Long id, AttendanceRecord record) {
        record.setId(id);
        return repository.save(record);
    }
    
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
