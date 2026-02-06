package com.demo.backend.controller;

import com.demo.backend.model.User;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    @GetMapping("/")
    public String home() {
        return "Backend is running";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        if ("admin".equals(user.getName()) &&
                "1234".equals(user.getPassword())) {
            return "YOU ARE LOGGED IN :-]";
        }
        return "LOGIN FAILED :-[";
    }
}
