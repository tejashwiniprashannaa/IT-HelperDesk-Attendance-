package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository repository;
    
    public Employee save(Employee employee) {
        return repository.save(employee);
    }
    
    public Optional<Employee> findById(Long id) {
        return repository.findById(id);
    }
    
    
    public List<Employee> findAll() {
        return repository.findAll();
    }
    
    public Employee update(Long id, Employee employee) {
        employee.setId(id);
        return repository.save(employee);
    }
    public void deleteById(Long id) {
    repository.deleteById(id);
}

}
