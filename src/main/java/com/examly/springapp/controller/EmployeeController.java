package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Employee;
import com.examly.springapp.service.EmployeeService;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return service.save(employee);
    }
    
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }
    
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.findAll();
    }
    
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        return service.update(id, employee);
    }
    @DeleteMapping("/{id}")

    public String deleteEmployee(@PathVariable Long id) {
    service.deleteById(id);
    return "Employee deleted successfully";
}

}

