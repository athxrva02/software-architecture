package com.group24.utils;

import com.group24.dto.thirdparty.BagApiResponse;
import com.group24.dto.thirdparty.IbanApiResponse;
import com.group24.dto.thirdparty.KvkApiResponse;
import com.group24.dto.thirdparty.LeiApiResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@Service
public class BedrijfsdataAdapter {

    private final WebClient webClient;
    private static final String BASE_URL = "https://free.bedrijfsdata.nl";

    public BedrijfsdataAdapter() {
        this.webClient = WebClient.builder()
                .baseUrl(BASE_URL)
                .build();
    }

    /**
     * Generic method to perform a GET request and handle responses.
     * @param uri The URI to request.
     * @param responseType The class of the response object.
     * @param <T> The generic type of the response.
     * @return An Optional containing the response DTO.
     */
    private <T> Optional<T> performGetRequest(URI uri, Class<T> responseType) {
        try {
            T response = this.webClient.get()
                    .uri(uri)
                    .retrieve()
                    .bodyToMono(responseType)
                    .block(); // Make the call synchronous for simplicity

            return Optional.ofNullable(response);
        } catch (Exception e) {
            System.err.println("API call to " + uri + " failed: " + e.getMessage());
            return Optional.empty();
        }
    }

    public Optional<BagApiResponse> getAddress(String postcode, String number, String suffix) {
        URI uri = UriComponentsBuilder.fromPath("/v1.1/bag")
                .queryParam("postcode", postcode)
                .queryParam("number", number)
                .queryParamIfPresent("suffix", Optional.ofNullable(suffix))
                .build()
                .toUri();

        Optional<BagApiResponse> response = performGetRequest(uri, BagApiResponse.class);
        if (response.isPresent() && "ok".equalsIgnoreCase(response.get().status()) && response.get().found() > 0) {
            return response;
        }
        return Optional.empty();
    }

    public Optional<KvkApiResponse> getKvkInfo(String kvkNumber) {
        URI uri = UriComponentsBuilder.fromPath("/v1.1/kvk")
                .queryParam("kvk", kvkNumber)
                .build()
                .toUri();

        Optional<KvkApiResponse> response = performGetRequest(uri, KvkApiResponse.class);
        if (response.isPresent() && "ok".equalsIgnoreCase(response.get().status()) && response.get().found() > 0) {
            return response;
        }
        return Optional.empty();
    }

    public Optional<LeiApiResponse> getLeiInfo(String leiNumber) {
        URI uri = UriComponentsBuilder.fromPath("/v1.1/lei")
                .queryParam("lei", leiNumber)
                .build()
                .toUri();

        Optional<LeiApiResponse> response = performGetRequest(uri, LeiApiResponse.class);
        if (response.isPresent() && "ok".equalsIgnoreCase(response.get().status()) && response.get().found() > 0) {
            return response;
        }
        return Optional.empty();
    }

    public Optional<IbanApiResponse> validateIban(String iban) {
        URI uri = UriComponentsBuilder.fromPath("/v1.1/iban")
                .queryParam("iban", iban)
                .build()
                .toUri();

        Optional<IbanApiResponse> response = performGetRequest(uri, IbanApiResponse.class);
        if (response.isPresent() && "ok".equalsIgnoreCase(response.get().status())) {
            return response;
        }
        return Optional.empty();
    }
}