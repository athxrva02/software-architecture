package com.group24.repository;

import com.group24.entity.Providers;
import com.group24.entity.Services;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceRepository extends JpaRepository<Services, String> {
    List<Services> findByProvider(Providers provider);
}
