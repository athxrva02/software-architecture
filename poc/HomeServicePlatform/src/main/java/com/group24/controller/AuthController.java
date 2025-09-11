package com.group24.controller;

import com.group24.dto.UserLoginDTO;
import com.group24.service.AuthService;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.Marker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@Log4j2
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/login")
    public String login(@RequestBody UserLoginDTO userLoginDTO) {
        return "";
    }

    @PostMapping("/check-health")
    public Boolean checkHealth() {
        try {
            return !authService.getAllUsers().isEmpty();
        }
        catch (Exception e) {
            log.error((Marker) e, e.getMessage());
            return false;
        }
    }
}
