package com.group24.controller;

import com.group24.dto.UserLoginDTO;
import com.group24.dto.UserRegisterDTO;
import com.group24.service.AuthService;
import com.group24.utils.JwtUtil;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@Log4j2
public class AuthController {

    @Autowired
    AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(@RequestBody UserLoginDTO userLoginDTO) {
        // AuthService should verify user from DB
        try
        {
            if (authService.validateUser(userLoginDTO.getEmailAddress(), userLoginDTO.getPassword())) {
                return JwtUtil.generateToken(userLoginDTO.getEmailAddress());
            }
        }
        catch (Exception e){
            log.error(e.getMessage());
        }

        return "Login Failed";
    }

    @PostMapping("/register")
    public String register(@RequestBody UserRegisterDTO dto) {
        try {
            Boolean created = authService.registerUser(dto);
            return created ? "User registered successfully!" : "Email already exists!";
        }
        catch (Exception e) {
            log.error(e);
            return "Some thing went wrong while registering user";
        }
    }

    @GetMapping("/check-health")
    public Boolean checkHealth() {
        try {
            return !authService.getAllUsers().isEmpty();
        }
        catch (Exception e) {
            log.error(e);
            return false;
        }
    }

    @GetMapping("/all-users")
    public List<String> allUsers() {
        try {
            return authService.getAllUsers();
        } catch (Exception e) {
            log.error(e);
            return null;
        }
    }

}
