package com.group24.service;

import com.group24.entity.Users;
import com.group24.enums.UserType;
import com.group24.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Service
public class AuthService {

    private final UserRepository userRepository;
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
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
