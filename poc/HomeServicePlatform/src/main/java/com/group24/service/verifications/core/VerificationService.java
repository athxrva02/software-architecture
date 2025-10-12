package com.group24.service.verifications.core;

import com.group24.dto.VerificationRequestDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface VerificationService {
    Boolean getVerificationStatus(String providerId);
    List<String> verify(VerificationRequestDTO verificationRequestDTO);
    void delete(String providerId);
    void saveVerificationStatus(VerificationRequestDTO verificationRequestDTO, Boolean verified);
}
