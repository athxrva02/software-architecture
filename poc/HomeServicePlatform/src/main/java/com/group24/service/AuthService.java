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
    public boolean validateUser(String emailAddress, String password) {
        return userRepository.findByEmail(emailAddress)
                .map(user -> passwordEncoder.matches(password, user.getPassword()))
                .orElse(false);
    }

    public Boolean registerUser(UserRegisterDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            return false; // already exists
        }

        Users user = new Users();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setCity(dto.getCity());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setCreatedAt(Timestamp.from(Instant.now()));
        var userType = dto.getUserType();
        switch (userType) {
            case "ADMIN" -> user.setUserType(UserType.ADMIN);
            case "USER" -> user.setUserType(UserType.CUSTOMER);
            case "PROFESSIONAL" -> user.setUserType(UserType.PROFESSIONAL);
        }

        userRepository.save(user);
        return true;
    }

    public List<String> getAllUsers() {
        populateBaseData();
        return userRepository.findAll().stream()
                .map(Users::getEmail)
                .toList();
    }

    private void populateBaseData() {
        // only populate if empty
        if (userRepository.count() == 0) {
            Timestamp now = Timestamp.from(Instant.now());

            List<Users> users = List.of(
                    createUser("Alice Johnson", "alice@example.com", "9876543210", "Amsterdam", "$2a$10$abcd1234fakehashhashhash", UserType.ADMIN, now),
                    createUser("Bob Smith", "bob@example.com", "9123456789", "Rotterdam", "$2a$10$abcd1234fakehashhashhash", UserType.CUSTOMER, now),
                    createUser("Charlie Brown", "charlie@example.com", "9988776655", "Utrecht", "$2a$10$abcd1234fakehashhashhash", UserType.PROFESSIONAL, now)
            );

            userRepository.saveAll(users);
        }
    }

    private Users createUser(String fullName, String email, String phone, String city, String encodedPassword, UserType type, Timestamp createdAt) {
        Users user = new Users();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setCity(city);
        user.setPassword(encodedPassword); // Already encoded hash
        user.setUserType(type);
        user.setCreatedAt(createdAt);
        return user;
    }

    public Users getUserByEmail(String emailAddress) {
        return userRepository.findByEmail(emailAddress)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
