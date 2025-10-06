package com.group24.controller;

import com.group24.dto.UserLoginDTO;
import com.group24.dto.UserRegisterDTO;
import com.group24.service.AuthService;
import com.group24.utils.JwtUtil;
import lombok.extern.log4j.Log4j2;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@Log4j2
public class AuthController {

    AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
public ResponseEntity<String> login(@RequestBody UserLoginDTO userLoginDTO) {
    try {
        if (authService.validateUser(userLoginDTO.getEmailAddress(), userLoginDTO.getPassword())) {
            // Return token with 200 OK
            return ResponseEntity.ok(JwtUtil.generateToken(userLoginDTO.getEmailAddress()));
        } else {
            //  Return 401 Unauthorized if validation fails
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    } catch (Exception e) {
        log.error(e.getMessage());
        // ⚠️ Return 500 Internal Server Error for unexpected issues
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Login Failed");
    }
}


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterDTO dto) {
        try {
            boolean created = authService.registerUser(dto);
            if (!created) {
                return ResponseEntity.badRequest().body("User already exists");
            }

            String token = JwtUtil.generateToken(dto.getEmail());
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return ResponseEntity.badRequest().body("Registration Failed");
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
