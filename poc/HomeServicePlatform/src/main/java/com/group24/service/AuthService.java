package com.group24.service;

import com.group24.entity.User;
import com.group24.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthService {

    private final UserRepository userRepository;
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<String> getAllUsers() {
        return userRepository.findAll().stream()
                .filter(user -> user.getEmail() != null && !user.getEmail().isEmpty())
                .map(User::getEmail)
                .toList();
    }

}
