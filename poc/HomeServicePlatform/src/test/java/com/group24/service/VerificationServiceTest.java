package com.group24.service;

import com.group24.dto.VerificationRequestDTO;
import com.group24.dto.thirdparty.BagApiResponse;
import com.group24.dto.thirdparty.IbanApiResponse;
import com.group24.dto.thirdparty.KvkApiResponse;
import com.group24.dto.thirdparty.LeiApiResponse;
import com.group24.entity.Verifications;
import com.group24.repository.VerificationsRepository;
import com.group24.service.verifications.impl.VerificationServiceImpl;
import com.group24.utils.BedrijfsdataAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VerificationServiceTest {

    @Mock
    private BedrijfsdataAdapter adapter;

    @Mock
    private VerificationsRepository verificationsRepository;

    @InjectMocks
    private VerificationServiceImpl verificationService;

    private VerificationRequestDTO verificationRequestDTO;
    private IbanApiResponse ibanApiResponse;
    private KvkApiResponse kvkApiResponse;
    private LeiApiResponse leiApiResponse;
    private BagApiResponse bagApiResponse;

    @BeforeEach
    void setUp() {
        verificationRequestDTO = new VerificationRequestDTO();
        verificationRequestDTO.setProvider_id("provider-123");
        verificationRequestDTO.setIban("NL91ABNA0417164300");
        verificationRequestDTO.setLegal_identifier("724500Y6DUVHQD6S0S21");
        verificationRequestDTO.setChamberOfCommerce("12345678");
        verificationRequestDTO.setPostcode("1012JS");
        verificationRequestDTO.setHouseNumber("1");
        verificationRequestDTO.setHouseNumberSuffix("A");

        // Mock API responses (Java records)
        ibanApiResponse = new IbanApiResponse("ok", true, "NL91ABNA0417164300", "ABN AMRO", "ABNANL2A");
        kvkApiResponse = new KvkApiResponse("ok", 1, java.util.List.of());
        leiApiResponse = new LeiApiResponse("ok", 1, java.util.List.of());
        bagApiResponse = new BagApiResponse("ok", 1, java.util.List.of());
    }

    @Test
    void testGetVerificationStatus_Success() {
        // Arrange
        when(verificationsRepository.findByProviderId("provider-123")).thenReturn(true);

        // Act
        Boolean status = verificationService.getVerificationStatus("provider-123");

        // Assert
        assertTrue(status);
        verify(verificationsRepository, times(1)).findByProviderId("provider-123");
    }

    @Test
    void testGetVerificationStatus_NotVerified() {
        // Arrange
        when(verificationsRepository.findByProviderId("provider-456")).thenReturn(false);

        // Act
        Boolean status = verificationService.getVerificationStatus("provider-456");

        // Assert
        assertFalse(status);
        verify(verificationsRepository, times(1)).findByProviderId("provider-456");
    }

    @Test
    void testVerify_AllValidationsPassed() {
        // Arrange
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertTrue(errors.isEmpty());

        verify(adapter, times(1)).validateIban("NL91ABNA0417164300");
        verify(adapter, times(1)).getKvkInfo("12345678");
        verify(adapter, times(1)).getLeiInfo("724500Y6DUVHQD6S0S21");
        verify(adapter, times(1)).getAddress("1012JS", "1", "A");
    }

    @Test
    void testVerify_IbanValidationFailed() {
        // Arrange
        when(adapter.validateIban(anyString())).thenReturn(Optional.empty());
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertEquals(1, errors.size());
        assertTrue(errors.contains("The provided IBAN is invalid or could not be verified."));

        verify(adapter, times(1)).validateIban("NL91ABNA0417164300");
    }

    @Test
    void testVerify_KvkValidationFailed() {
        // Arrange
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.empty());
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertEquals(1, errors.size());
        assertTrue(errors.contains("The Chamber of Commerce (KVK) number is invalid or not found."));

        verify(adapter, times(1)).getKvkInfo("12345678");
    }

    @Test
    void testVerify_LeiValidationFailed() {
        // Arrange
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.empty());
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertEquals(1, errors.size());
        assertTrue(errors.contains("The Legal Entity Identifier (LEI) is invalid or not found."));

        verify(adapter, times(1)).getLeiInfo("724500Y6DUVHQD6S0S21");
    }

    @Test
    void testVerify_AddressValidationFailed() {
        // Arrange
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.empty());

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertEquals(1, errors.size());
        assertTrue(errors.contains("The address (postcode and house number) could not be found."));

        verify(adapter, times(1)).getAddress("1012JS", "1", "A");
    }

    @Test
    void testVerify_AllValidationsFailed() {
        // Arrange
        when(adapter.validateIban(anyString())).thenReturn(Optional.empty());
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.empty());
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.empty());
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.empty());

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertEquals(4, errors.size());
        assertTrue(errors.contains("The provided IBAN is invalid or could not be verified."));
        assertTrue(errors.contains("The Chamber of Commerce (KVK) number is invalid or not found."));
        assertTrue(errors.contains("The Legal Entity Identifier (LEI) is invalid or not found."));
        assertTrue(errors.contains("The address (postcode and house number) could not be found."));
    }

    @Test
    void testVerify_MissingIban() {
        // Arrange
        verificationRequestDTO.setIban(null);
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertTrue(errors.contains("IBAN is missing."));
        verify(adapter, never()).validateIban(anyString());
    }

    @Test
    void testVerify_BlankIban() {
        // Arrange
        verificationRequestDTO.setIban("   ");
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertTrue(errors.contains("IBAN is missing."));
        verify(adapter, never()).validateIban(anyString());
    }

    @Test
    void testVerify_MissingKvk() {
        // Arrange
        verificationRequestDTO.setChamberOfCommerce(null);
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertTrue(errors.contains("Chamber of Commerce number is missing."));
        verify(adapter, never()).getKvkInfo(anyString());
    }

    @Test
    void testVerify_MissingLei() {
        // Arrange
        verificationRequestDTO.setLegal_identifier(null);
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getAddress(anyString(), anyString(), anyString())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertTrue(errors.contains("Legal Entity Identifier is missing."));
        verify(adapter, never()).getLeiInfo(anyString());
    }

    @Test
    void testVerify_MissingPostcode() {
        // Arrange
        verificationRequestDTO.setPostcode(null);
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertTrue(errors.contains("Postcode and house number are required for address verification."));
        verify(adapter, never()).getAddress(anyString(), anyString(), anyString());
    }

    @Test
    void testVerify_MissingHouseNumber() {
        // Arrange
        verificationRequestDTO.setHouseNumber(null);
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertTrue(errors.contains("Postcode and house number are required for address verification."));
        verify(adapter, never()).getAddress(anyString(), anyString(), anyString());
    }

    @Test
    void testSaveVerificationStatus_Verified() {
        // Arrange
        when(verificationsRepository.save(any(Verifications.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        verificationService.saveVerificationStatus(verificationRequestDTO, true);

        // Assert
        verify(verificationsRepository, times(1)).save(any(Verifications.class));
    }

    @Test
    void testSaveVerificationStatus_NotVerified() {
        // Arrange
        when(verificationsRepository.save(any(Verifications.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        verificationService.saveVerificationStatus(verificationRequestDTO, false);

        // Assert
        verify(verificationsRepository, times(1)).save(any(Verifications.class));
    }

    @Test
    void testSaveVerificationStatus_VerifyEntityFields() {
        // Arrange
        when(verificationsRepository.save(any(Verifications.class))).thenAnswer(invocation -> {
            Verifications savedVerification = invocation.getArgument(0);

            // Verify the entity fields
            assertEquals("provider-123", savedVerification.getProviderId());
            assertEquals("NL91ABNA0417164300", savedVerification.getIban());
            assertEquals("724500Y6DUVHQD6S0S21", savedVerification.getLegalIdentifier());
            assertEquals("12345678", savedVerification.getChamberOfCommerce());
            assertEquals("1012JS", savedVerification.getPostcode());
            assertEquals("1", savedVerification.getHouseNumber());
            assertEquals("A", savedVerification.getHouseNumberSuffix());
            assertTrue(savedVerification.isVerified());

            return savedVerification;
        });

        // Act
        verificationService.saveVerificationStatus(verificationRequestDTO, true);

        // Assert
        verify(verificationsRepository, times(1)).save(any(Verifications.class));
    }

    @Test
    void testDelete_Success() {
        // Arrange
        String providerId = "provider-123";
        doNothing().when(verificationsRepository).deleteByProviderId(providerId);

        // Act
        verificationService.delete(providerId);

        // Assert
        verify(verificationsRepository, times(1)).deleteByProviderId(providerId);
    }

    @Test
    void testDelete_DifferentProvider() {
        // Arrange
        String providerId = "provider-456";
        doNothing().when(verificationsRepository).deleteByProviderId(providerId);

        // Act
        verificationService.delete(providerId);

        // Assert
        verify(verificationsRepository, times(1)).deleteByProviderId(providerId);
    }

    @Test
    void testVerify_WithoutHouseNumberSuffix() {
        // Arrange
        verificationRequestDTO.setHouseNumberSuffix(null);
        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(eq("1012JS"), eq("1"), isNull())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors = verificationService.verify(verificationRequestDTO);

        // Assert
        assertNotNull(errors);
        assertTrue(errors.isEmpty());
        verify(adapter, times(1)).getAddress("1012JS", "1", null);
    }

    @Test
    void testVerify_MultipleProvidersSequentially() {
        // Arrange
        VerificationRequestDTO provider1 = new VerificationRequestDTO();
        provider1.setProvider_id("provider-1");
        provider1.setIban("NL91ABNA0417164300");
        provider1.setLegal_identifier("724500Y6DUVHQD6S0S21");
        provider1.setChamberOfCommerce("12345678");
        provider1.setPostcode("1012JS");
        provider1.setHouseNumber("1");

        VerificationRequestDTO provider2 = new VerificationRequestDTO();
        provider2.setProvider_id("provider-2");
        provider2.setIban("NL12RABO0123456789");
        provider2.setLegal_identifier("549300ABCDEFGHIJKL12");
        provider2.setChamberOfCommerce("87654321");
        provider2.setPostcode("1234AB");
        provider2.setHouseNumber("10");

        when(adapter.validateIban(anyString())).thenReturn(Optional.of(ibanApiResponse));
        when(adapter.getKvkInfo(anyString())).thenReturn(Optional.of(kvkApiResponse));
        when(adapter.getLeiInfo(anyString())).thenReturn(Optional.of(leiApiResponse));
        when(adapter.getAddress(eq("1012JS"), eq("1"), isNull())).thenReturn(Optional.of(bagApiResponse));
        when(adapter.getAddress(eq("1234AB"), eq("10"), isNull())).thenReturn(Optional.of(bagApiResponse));

        // Act
        List<String> errors1 = verificationService.verify(provider1);
        List<String> errors2 = verificationService.verify(provider2);

        // Assert
        assertTrue(errors1.isEmpty());
        assertTrue(errors2.isEmpty());

        verify(adapter, times(2)).validateIban(anyString());
        verify(adapter, times(2)).getKvkInfo(anyString());
        verify(adapter, times(2)).getLeiInfo(anyString());
        verify(adapter, times(1)).getAddress("1012JS", "1", null);
        verify(adapter, times(1)).getAddress("1234AB", "10", null);
    }
}
