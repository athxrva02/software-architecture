package com.group24.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@Entity(name = "Services")
@NoArgsConstructor
@AllArgsConstructor
public class Services {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "service_id", unique = true, nullable = false)
    private String serviceID;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id", nullable = false)
    private Providers provider;

    @Column(name = "service_type", length = 50, nullable = false)
    private String serviceType;

    @Column(name = "price_hour", precision = 10, scale = 2, nullable = false)
    private BigDecimal priceHour;
}
