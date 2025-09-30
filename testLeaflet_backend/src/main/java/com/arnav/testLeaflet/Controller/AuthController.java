package com.arnav.testLeaflet.Controller;

import com.arnav.testLeaflet.Service.AuthService;
import com.arnav.testLeaflet.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private AuthService service;

    @GetMapping("/users")
    public List<Users> getUsers(){
        return service.getAllUsers();
    }

    @PostMapping("/user/register")
    public ResponseEntity<Users> addUser(@RequestBody  Users user){
        Users savedUser = service.addUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @PostMapping("/user/login")
    public ResponseEntity<?> login(@RequestBody Users loginRequest){
        Users user = service.validateUser(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        );
        if(user != null){
            return ResponseEntity.ok(user);
        }else{
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Username or password");
        }
    }
}
