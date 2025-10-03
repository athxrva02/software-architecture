package com.group24.service.verifications.impl;

import com.group24.dto.VerificationRequestDTO;
import com.group24.repository.VerificationsRepository;
import com.group24.service.verifications.core.VerificationService;
import com.group24.utils.BedrijfsdataAdapter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VerificationServiceImpl implements VerificationService {

    private final BedrijfsdataAdapter adapter;
    private final VerificationsRepository verificationsRepository;

    public VerificationServiceImpl(BedrijfsdataAdapter adapter, VerificationsRepository verificationsRepository) {
        this.adapter = adapter;
        this.verificationsRepository = verificationsRepository;
    }


    @Override
    public Boolean getVerificationStatus(String providerId) {
        return verificationsRepository.findByProviderId(providerId);
    }

    @Override
    public List<String> verify(VerificationRequestDTO verificationRequestDTO) {
        List<String> errors = new ArrayList<>();

        adapter.validateIban(verificationRequestDTO.getIban());

        return List.of();
    }

    @Override
    public void delete(String providerId) {
        verificationsRepository.deleteByProviderId(providerId);
    }
}
