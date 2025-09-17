package com.group24.service;

import com.group24.entity.Users;
import com.group24.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    private final UserRepository userRepository;
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<String> getAllUsers() {
        return userRepository.findAll().stream()
                .map(Users::getEmail)
                .toList();
    }

}
