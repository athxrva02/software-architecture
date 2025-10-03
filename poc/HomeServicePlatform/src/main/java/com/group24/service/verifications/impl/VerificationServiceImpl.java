package com.group24.service.verifications.impl;

import com.group24.dto.VerificationRequestDTO;
import com.group24.entity.Verifications;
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
        List<String> errors = doThirdPartyVerification(verificationRequestDTO);
        saveVerificationStatus(verificationRequestDTO, errors.isEmpty());
        return errors;
    }

    private List<String> doThirdPartyVerification(VerificationRequestDTO verificationRequestDTO) {
        List<String> errors = new ArrayList<>();

        if (verificationRequestDTO.getIban() != null && !verificationRequestDTO.getIban().isBlank()) {
            if (adapter.validateIban(verificationRequestDTO.getIban()).isEmpty()) {
                errors.add("The provided IBAN is invalid or could not be verified.");
            }
        } else {
            errors.add("IBAN is missing.");
        }

        if (verificationRequestDTO.getChamberOfCommerce() != null && !verificationRequestDTO.getChamberOfCommerce().isBlank()) {
            if (adapter.getKvkInfo(verificationRequestDTO.getChamberOfCommerce()).isEmpty()) {
                errors.add("The Chamber of Commerce (KVK) number is invalid or not found.");
            }
        } else {
            errors.add("Chamber of Commerce number is missing.");
        }

        if (verificationRequestDTO.getLegal_identifier() != null && !verificationRequestDTO.getLegal_identifier().isBlank()) {
            if (adapter.getLeiInfo(verificationRequestDTO.getLegal_identifier()).isEmpty()) {
                errors.add("The Legal Entity Identifier (LEI) is invalid or not found.");
            }
        } else {
            errors.add("Legal Entity Identifier is missing.");
        }

        if (verificationRequestDTO.getPostcode() != null && verificationRequestDTO.getHouseNumber() != null) {
            if (adapter.getAddress(
                    verificationRequestDTO.getPostcode(),
                    verificationRequestDTO.getHouseNumber(),
                    verificationRequestDTO.getHouseNumberSuffix()
            ).isEmpty()) {
                errors.add("The address (postcode and house number) could not be found.");
            }
        } else {
            errors.add("Postcode and house number are required for address verification.");
        }

        return errors;
    }

    private void saveVerificationStatus(VerificationRequestDTO verificationRequestDTO, Boolean verified) {
        Verifications verifications = makeVerificationsEntity(verificationRequestDTO, verified);
        verificationsRepository.save(verifications);
    }

    private static Verifications makeVerificationsEntity(VerificationRequestDTO verificationRequestDTO, Boolean verified) {
        Verifications verifications = new Verifications();

        verifications.setProviderId(verificationRequestDTO.getProvider_id());
        verifications.setIban(verificationRequestDTO.getIban());
        verifications.setLegalIdentifier(verificationRequestDTO.getLegal_identifier());
        verifications.setChamberOfCommerce(verificationRequestDTO.getChamberOfCommerce());
        verifications.setPostcode(verificationRequestDTO.getPostcode());
        verifications.setHouseNumber(verificationRequestDTO.getHouseNumber());
        verifications.setHouseNumberSuffix(verificationRequestDTO.getHouseNumberSuffix());
        verifications.setVerified(verified);
        return verifications;
    }

    @Override
    public void delete(String providerId) {
        verificationsRepository.deleteByProviderId(providerId);
    }
}
