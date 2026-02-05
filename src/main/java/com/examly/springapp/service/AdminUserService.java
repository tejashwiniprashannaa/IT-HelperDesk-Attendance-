package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;
import java.util.List;
import java.util.Optional;

@Service
public class AdminUserService {
    
    @Autowired
    private AdminUserRepository repository;
    
    public AdminUser save(AdminUser admin) {
        return repository.save(admin);
    }
    
    public Optional<AdminUser> findById(Long id) {
        return repository.findById(id);
    }
    
    public List<AdminUser> findAll() {
        return repository.findAll();
    }
    
    public AdminUser update(Long id, AdminUser admin) {
        admin.setId(id);
        return repository.save(admin);
    }
    
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
