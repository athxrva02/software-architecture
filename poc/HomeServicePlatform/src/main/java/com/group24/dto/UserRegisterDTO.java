package com.group24.dto;

import com.group24.enums.UserType;
import lombok.Data;

@Data
public class UserRegisterDTO {
    private String email;
    private String password;
    private UserType userType; // customer / admin / provider?

}