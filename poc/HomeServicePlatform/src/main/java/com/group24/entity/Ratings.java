package com.group24.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@Entity(name = "ratings")
@NoArgsConstructor
@AllArgsConstructor
public class Ratings {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", unique = true, nullable = false)
    private String id;

    @Column(name = "created_at", nullable = false)
    private Timestamp createdAt;

    @Column(name = "provider_id", nullable = false)
    private String provider_id;

    @Column(name = "booking_id", nullable = false)
    private String booking_id;

    @Column(name = "rating", nullable = false)
    private Double rating;

    @Column(name = "review")
    private String review;
}
