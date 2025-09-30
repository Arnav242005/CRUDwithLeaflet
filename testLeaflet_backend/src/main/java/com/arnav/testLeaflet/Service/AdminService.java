package com.arnav.testLeaflet.Service;

import com.arnav.testLeaflet.Repository.AdminRepo;
import com.arnav.testLeaflet.model.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepo repo;

    public Admin LoginAsAdmin(String username, String password) {
        return repo.findByUsernameAndPassword(username, password)
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));    }
}
