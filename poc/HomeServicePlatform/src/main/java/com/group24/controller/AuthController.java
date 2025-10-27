package com.group24.controller;

import com.group24.dto.UserLoginDTO;
import com.group24.dto.UserRegisterDTO;
import com.group24.service.AuthService;
import com.group24.utils.JwtUtil;
import lombok.extern.log4j.Log4j2;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@Log4j2
public class AuthController {

    AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody UserLoginDTO request) {
        Map<String, Object> response = new HashMap<>();
        try {
            // Basic input validation (400 Bad Request)
            if (request == null ||
                    request.getEmailAddress() == null || request.getEmailAddress().isBlank() ||
                    request.getPassword() == null || request.getPassword().isBlank()) {
                response.put("error", "Email and password are required");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }

            // Validate user credentials (401 Unauthorized)
            boolean valid = authService.validateUser(request.getEmailAddress(), request.getPassword());
            if (!valid) {
                response.put("error", "Invalid credentials");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

            // Fetch user details and generate token (200 OK)
            var user = authService.getUserByEmail(request.getEmailAddress());
            String jwt = JwtUtil.generateToken(user.getEmail());

            response.put("token", jwt);
            response.put("userId", user.getId());
            response.put("email", user.getEmail());
            response.put("userType", user.getUserType().toString());

            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            // Unexpected error (500 Internal Server Error)
         log.error("Login failed for {}", request != null ? request.getEmailAddress() : "(null)", ex);
            response.put("error", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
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
        @GetMapping("/user-id")
        public ResponseEntity<Map<String, Object>> getUserIdByEmail(@RequestParam("email") String email) {
            var user = authService.getUserByEmail(email);
            Map<String, Object> res = new HashMap<>();
            res.put("id", user.getId());
            res.put("email", user.getEmail());
            return ResponseEntity.ok(res);
        }


}
