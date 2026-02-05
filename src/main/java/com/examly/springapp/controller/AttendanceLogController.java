package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceLogController {

    @Autowired
    private AttendanceLogService service;

    @PostMapping("/checkin")
    public AttendanceLog checkIn(@RequestBody Map<String, String> request) {
        String employeeCode = request.get("employeeCode");
        return service.checkIn(employeeCode);
    }
    
    @PostMapping("/checkout")
    public AttendanceLog checkOut(@RequestBody Map<String, String> request) {
        String employeeCode = request.get("employeeCode");
        return service.checkOut(employeeCode);
    }
    
    @GetMapping
    public List<AttendanceLog> getAllAttendance() {
        return service.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AttendanceLog addAttendanceLog(@RequestBody AttendanceLog log) {
        return service.save(log);
    }
    
    @PutMapping("/{id}")
    public AttendanceLog updateAttendanceLog(@PathVariable Long id, @RequestBody AttendanceLog log) {
        return service.update(id, log);
    }
}

