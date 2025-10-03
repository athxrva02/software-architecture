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
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setCreatedAt(Timestamp.from(Instant.now()));
        user.setUserType(dto.getUserType() != null ? dto.getUserType() : UserType.CUSTOMER);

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
                    new Users(0, now, "alice@example.com", "$2a$10$abcd1234fakehashhashhash", UserType.ADMIN),
                    new Users(0, now, "bob@example.com", "$2a$10$abcd1234fakehashhashhash", UserType.CUSTOMER),
                    new Users(0, now, "charlie@example.com", "$2a$10$abcd1234fakehashhashhash",UserType.PROFESSIONAL)
            );

            userRepository.saveAll(users);
        }
    }

}
