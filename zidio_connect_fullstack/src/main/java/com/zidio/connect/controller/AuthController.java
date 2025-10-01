
package com.zidio.connect.controller;

import com.zidio.connect.model.User;
import com.zidio.connect.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {
    @Autowired
    private UserRepository userRepo;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String,String> body){
        String name=body.get("name"), email=body.get("email"), password=body.get("password"), role=body.get("role");
        if(email==null||password==null) return ResponseEntity.badRequest().body(Map.of("error","email and password required"));
        if(userRepo.findByEmail(email).isPresent()) return ResponseEntity.badRequest().body(Map.of("error","email exists"));
        User u=new User(name,email,password,role==null? "STUDENT":role);
        userRepo.save(u);
        return ResponseEntity.ok(Map.of("message","registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body){
        String email=body.get("email"), password=body.get("password");
        Optional<User> ou = userRepo.findByEmail(email);
        if(ou.isEmpty() || !ou.get().getPassword().equals(password)) return ResponseEntity.status(401).body(Map.of("error","invalid credentials"));
        // very simple token (NOT secure) - use for demo only
        String token = UUID.randomUUID().toString();
        // return user info and token
        return ResponseEntity.ok(Map.of("token", token, "user", Map.of("id", ou.get().getId(), "name", ou.get().getName(), "email", ou.get().getEmail(), "role", ou.get().getRole())));
    }
}
