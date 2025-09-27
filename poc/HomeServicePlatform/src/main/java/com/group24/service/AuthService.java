package com.group24.service;

import com.group24.dto.UserRegisterDTO;
import com.group24.entity.Users;
import com.group24.enums.UserType;
import com.group24.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public boolean registerUser(UserRegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            return false; // already exists
        }

        Users user = new Users();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setCreatedAt(Timestamp.from(Instant.now()));
        user.setUserType(dto.getUserType() != null ? dto.getUserType() : UserType.CUSTOMER);

        userRepository.save(user);
        return true;
    }

    public List<String> getAllUsers() {
        return userRepository.findAll().stream()
                .map(Users::getEmail)
                .toList();
    }

}
