package com.group24.service;

import com.group24.dto.ProviderDTO;
import com.group24.dto.ServiceDTO;
import com.group24.dto.VerificationRequestDTO;
import com.group24.entity.Providers;
import com.group24.entity.Services;
import com.group24.enums.UserType;
import com.group24.exceptions.CustomException;
import com.group24.service.AuthService;
import com.group24.repository.UserRepository;
import com.group24.service.verifications.core.VerificationService;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.group24.dto.UserRegisterDTO;
import com.group24.enums.ProviderStatus;
import com.group24.repository.ProviderRepository;
import com.group24.repository.ServiceRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class ProviderService {

    private final  ProviderRepository providerRepository;
    private final  ServiceRepository serviceRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final VerificationService verificationService;
    public ProviderService(ProviderRepository providerRepository, ServiceRepository serviceRepository,
                           UserRepository userRepository,PasswordEncoder passwordEncoder, VerificationService verificationService) {
        this.providerRepository = providerRepository;
        this.serviceRepository = serviceRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.verificationService = verificationService;
    }
    public void saveProvider(ProviderDTO dto) {
        //Verify
//        List<String> errors = verificationService.verify(convertToVerificationDTO(dto));
//        if (!errors.isEmpty()) {
//            throw new CustomException("Verification Failed: " + errors);
//        }
        UserRegisterDTO providerRegDTO = new UserRegisterDTO();
        providerRegDTO.setEmail(dto.getEmail());
        providerRegDTO.setPassword(dto.getPassword());
        providerRegDTO.setPhone(dto.getPhone());
        providerRegDTO.setCity(dto.getCity());
        providerRegDTO.setFullName(dto.getName());
        providerRegDTO.setUserType("PROFESSIONAL");
        AuthService connectUser = new AuthService(userRepository, passwordEncoder);
        connectUser.registerUser(providerRegDTO);
        Providers provider = new Providers();
        provider.setName(dto.getName());
        provider.setEmail(dto.getEmail());
        provider.setPhone(dto.getPhone());
        provider.setDescription(dto.getDescription());
        provider.setStreetName(dto.getStreetName());
        provider.setUnitNo(dto.getUnitNo());
        provider.setCity(dto.getCity());
        provider.setPostCode(dto.getPostCode());
        provider.setCreatedAt(Timestamp.from(Instant.now()));
        provider.setStatus(ProviderStatus.INACTIVE);
        provider.setIban(dto.getIban());
        provider.setLegalIdentifier(dto.getLegalIdentifier());
        provider.setCoc(dto.getCoc());
        Providers savedProvider = providerRepository.save(provider);
        List<Services> servicesList= new ArrayList<>();
        List<String> serviceTypeList = dto.getServiceType();
        for(String serviceType:serviceTypeList)
        {
            int index = serviceTypeList.indexOf(serviceType);
            Services service=new Services();
            service.setProvider(savedProvider);
            service.setServiceType(serviceType);
            service.setPriceHour(dto.getPriceHour().get(index));
            servicesList.add(service);
        }
        serviceRepository.saveAll(servicesList);

    }

    private VerificationRequestDTO convertToVerificationDTO(ProviderDTO dto) {
        VerificationRequestDTO verificationRequestDTO = new VerificationRequestDTO();
        verificationRequestDTO.setIban(dto.getIban());
        verificationRequestDTO.setPostcode(dto.getPostCode());
        verificationRequestDTO.setHouseNumber(dto.getUnitNo());
        verificationRequestDTO.setLegal_identifier(dto.getLegalIdentifier());
        verificationRequestDTO.setChamberOfCommerce(dto.getCoc());
        verificationRequestDTO.setHouseNumberSuffix(dto.getStreetName());
        return verificationRequestDTO;
    }

    public List<Providers> getAllUsers() {
        //createDummyProvider();
        return providerRepository.findAll();
    }

    public List<ServiceDTO> getAllServices(){
            List<Services> services = serviceRepository.findAll();
            return services.stream().map(service -> {
            ServiceDTO dto = new ServiceDTO();
            dto.setServiceType(service.getServiceType());
            dto.setPriceHour(service.getPriceHour());
            dto.setProviderId(service.getProvider().getProviderID());
            dto.setServiceID(service.getServiceID());
            return dto;
        }).collect(Collectors.toList());
    }

    public void createDummyProvider() {
        Providers provider = new Providers();
        provider.setName("Dummy Provider");
        provider.setPhone("1234567890");
        provider.setDescription("This is a dummy provider for testing.");
        provider.setStreetName("123 Test St");
        provider.setUnitNo("Unit 1");
        provider.setCity("Testville");
        provider.setPostCode("00000");
        provider.setLegalIdentifier("DUMMY123");
        provider.setIban("NL91ABNA0417164300");
        provider.setCoc("COC12345");
        provider.setEmail("dummy@example.com");
        provider.setStatus(ProviderStatus.ACTIVE);
        provider.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        provider.setAvgRating(BigDecimal.valueOf(4.5));
        provider.setReviewCount(10);
        provider.setSearchKeywords("dummy, test");

        Providers savedProvider = providerRepository.save(provider);

        Services electrician = new Services();
        electrician.setProvider(savedProvider);
        electrician.setServiceType("electrician");
        electrician.setPriceHour(BigDecimal.valueOf(50.0));

        Services plumber = new Services();
        plumber.setProvider(savedProvider);
        plumber.setServiceType("plumber");
        plumber.setPriceHour(BigDecimal.valueOf(60.0));

        serviceRepository.save(electrician);
        serviceRepository.save(plumber);
    }
    public void clearAll()
    {
        serviceRepository.deleteAll();
        providerRepository.deleteAll();
    }

    public String getDisplayNameById(String id) {
        final String fallback = "Provider" + (id != null && !id.isBlank() ? " " + id : "");

        try {
            if (id == null || id.isBlank()) {
                return "Provider";
            }

            var maybe = providerRepository.findNameByProviderID(id);
            if (maybe.isPresent()) {
                var p = maybe.get();
                var name = p.getName();
                if (name != null && !name.isBlank()) {
                    return name;
                }
            }

            return providerRepository.findById(id)
                    .map(p -> {
                        String name = p.getName();
                        return (name != null && !name.isBlank()) ? name : fallback;
                    })
                    .orElse(fallback);

        } catch (Exception ex) {
            return fallback;
        }
    }



}

