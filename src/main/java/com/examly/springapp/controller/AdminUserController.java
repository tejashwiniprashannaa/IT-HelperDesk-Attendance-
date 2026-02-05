package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private AdminUserService service;

    @PostMapping("/create")
    public AdminUser addAdmin(@RequestBody AdminUser admin) {
        return service.save(admin);
    }
    
    @GetMapping("/{id}")
    public AdminUser getAdmin(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }
    
    @GetMapping
    public List<AdminUser> getAllAdmins() {
        return service.findAll();
    }
    
    @PutMapping("/{id}")
    public AdminUser updateAdmin(@PathVariable Long id, @RequestBody AdminUser admin) {
        return service.update(id, admin);
    }
    
    @DeleteMapping("/{id}")
    public String deleteAdmin(@PathVariable Long id) {
        service.deleteById(id);
        return "Admin deleted successfully";
    }
}


