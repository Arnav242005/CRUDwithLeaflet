package com.arnav.testLeaflet.Service;

import com.arnav.testLeaflet.Repository.UserRepo;
import com.arnav.testLeaflet.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    @Autowired
    private UserRepo repo;

    public Users addUser(Users user) {
        return repo.save(user);
    }

    public Users validateUser(String username, String password) {
        Users user = repo.findByUsername(username).orElse(null);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public List<Users> getAllUsers() {
        return repo.findAll();
    }
}
