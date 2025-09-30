package com.arnav.testLeaflet.Controller;

import com.arnav.testLeaflet.Service.AdminService;
import com.arnav.testLeaflet.model.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost/3000")
@RequestMapping("/auth")
public class AdminController {

    @Autowired
    private AdminService service;

    @PostMapping("/admin/login")
    public ResponseEntity<?> loginAdmin(@RequestBody Admin loginAdmin){
        Admin admin = service.LoginAsAdmin(loginAdmin.getUsername(), loginAdmin.getPassword());
        if(admin != null){
            return ResponseEntity.ok(admin);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Username and Password");
        }
    }

}
