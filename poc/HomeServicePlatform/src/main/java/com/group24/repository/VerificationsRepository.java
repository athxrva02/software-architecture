package com.group24.repository;

import com.group24.entity.Verifications;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VerificationsRepository extends JpaRepository<Verifications, String> {
    boolean findByProviderId(String providerId);
    void deleteByProviderId(String providerId);
}
