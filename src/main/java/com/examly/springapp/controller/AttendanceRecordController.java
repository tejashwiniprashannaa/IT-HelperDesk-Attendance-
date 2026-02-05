package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.service.AttendanceRecordService;
import java.util.List;

@RestController
@RequestMapping("/attendance-record")
public class AttendanceRecordController {

    @Autowired
    private AttendanceRecordService service;

    @GetMapping
    public List<AttendanceRecord> getAllRecords() {
        return service.findAll();
    }
    
    @PostMapping
    public AttendanceRecord addRecord(@RequestBody AttendanceRecord record) {
        return service.save(record);
    }
    
    @GetMapping("/{id}")
    public AttendanceRecord getRecord(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }
    
    @PutMapping("/{id}")
    public AttendanceRecord updateRecord(@PathVariable Long id, @RequestBody AttendanceRecord record) {
        return service.update(id, record);
    }
    
    @DeleteMapping("/{id}")
    public String deleteRecord(@PathVariable Long id) {
        service.deleteById(id);
        return "Record deleted successfully";
    }
}
