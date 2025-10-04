package com.group24.entity;

import com.group24.enums.UserType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@Entity(name = "Users_Supabase")
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", unique = true, nullable = false)
    private long id;

    @Column(name = "created_at", nullable = false)
    private Timestamp createdAt;

    @Column(name = "email_address", nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String password;

    @Column(name = "type", nullable = false)
    private UserType userType;

    @Column(nullable = true)
    private String fullName;


    @Column(nullable = true)
    private String phone;

    @Column(nullable = true)
    private String city;

}
