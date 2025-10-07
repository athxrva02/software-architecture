package com.group24.entity;

import com.group24.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "bookings")
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Long bookingId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "provider_id", nullable = false)
    private Long providerId;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "booking_datetime", nullable = false)
    private LocalDateTime bookingDateTime;

    @Column(nullable = false)
    private String city;

    @Column(name = "service_type", nullable = false)
    private String serviceType;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    public Booking(Long userId, Long providerId, BigDecimal price, LocalDateTime bookingDateTime, String city, String serviceType) {
        this.userId = userId;
        this.providerId = providerId;
        this.price = price;
        this.bookingDateTime = bookingDateTime;
        this.city = city;
        this.serviceType = serviceType;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) {
            status = BookingStatus.PENDING;
        }
    }

}
