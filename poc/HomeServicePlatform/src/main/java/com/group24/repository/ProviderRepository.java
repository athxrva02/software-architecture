package com.group24.repository;

import com.group24.entity.Providers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProviderRepository extends JpaRepository<Providers, String> {
    Boolean existsByEmail(String email);
    Optional<Providers> findByEmail(String email);
    Optional<Providers> findNameByProviderID(String providerID);
}
