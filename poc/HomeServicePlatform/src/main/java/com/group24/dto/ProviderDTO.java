package com.group24.dto;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class ProviderDTO {

    private String name;
    private String email;
    private String password;
    private String phone;
    private String description;
    private String streetName;
    private String unitNo;
    private String city;
    private String postCode;
    private String legalIdentifier;
    private String iban;
    private String coc;
    private List<BigDecimal> priceHour;
    private List<String> serviceType;

}