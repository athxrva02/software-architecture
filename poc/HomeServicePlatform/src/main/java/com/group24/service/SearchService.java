package com.group24.service;

import com.group24.dto.ProviderSearchDTO;
import com.group24.repository.SearchRepository;
// import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
public class SearchService {

    private final SearchRepository searchRepository;

    public SearchService(SearchRepository searchRepository) {
        this.searchRepository = searchRepository;
    }

    /**
     * Search providers based on keyword, city, and optional sorting
     */
    public List<ProviderSearchDTO> searchProviders(String keyword, String city, String sortBy, String order) {
        List<ProviderSearchDTO> providers = searchRepository.searchProviders(keyword, city);

        if (sortBy != null) {
            Comparator<ProviderSearchDTO> comparator = null;

            switch (sortBy.toLowerCase()) {
                case "rating":
                    comparator = Comparator.comparing(ProviderSearchDTO::getAvgRating, Comparator.nullsLast(BigDecimal::compareTo));
                    break;
                case "price":
                    comparator = Comparator.comparing(ProviderSearchDTO::getPrice, Comparator.nullsLast(BigDecimal::compareTo));
                    break;
            }

            if (comparator != null) {
                if ("desc".equalsIgnoreCase(order)) {
                    comparator = comparator.reversed();
                }
                providers = providers.stream().sorted(comparator).toList();
            }
        } else {
            // Default relevance sort: avg_rating DESC, price ASC
            providers = providers.stream()
                    .sorted(
                        Comparator.comparing(ProviderSearchDTO::getAvgRating, Comparator.nullsLast(BigDecimal::compareTo)).reversed()
                        .thenComparing(Comparator.comparing(ProviderSearchDTO::getPrice, Comparator.nullsLast(BigDecimal::compareTo)))
                    )
                    .toList();
        }

        return providers;
    }

    // /**
    //  * Populate dummy data
    //  */
    // @Transactional
    // public void populateBaseData() {
    //     if (searchRepository.count() == 0) {
    //         Timestamp now = Timestamp.from(Instant.now());

    //         // --- Providers ---
    //         Providers alice = new Providers();
    //         alice.setCreatedAt(now);
    //         alice.setName("Alice Plumbing Co.");
    //         alice.setEmail("alice@example.com");
    //         alice.setPhone("1234567890");
    //         alice.setDescription("Expert plumbing services for bathrooms and kitchens.");
    //         alice.setProfilePicUrl("https://example.com/alice.jpg");
    //         alice.setStatus(ProviderStatus.ACTIVE);
    //         alice.setStreetName("Main Street");
    //         alice.setUnitNo("Unit 1A");
    //         alice.setCity("New York");
    //         alice.setPostCode("10001");
    //         alice.setAvgRating(new BigDecimal("4.5"));
    //         alice.setReviewCount(12);
    //         alice.setSearchKeywords("plumber bathroom");
    //         alice.setTags("water pipes");

    //         Providers bob = new Providers();
    //         bob.setCreatedAt(now);
    //         bob.setName("Bob's Cleaning");
    //         bob.setEmail("bob@example.com");
    //         bob.setPhone("0987654321");
    //         bob.setDescription("Residential and office cleaning services.");
    //         bob.setProfilePicUrl("https://example.com/bob.jpg");
    //         bob.setStatus(ProviderStatus.ACTIVE);
    //         bob.setStreetName("Broadway");
    //         bob.setUnitNo("Unit 23B");
    //         bob.setCity("New York");
    //         bob.setPostCode("10002");
    //         bob.setAvgRating(new BigDecimal("4.0"));
    //         bob.setReviewCount(8);
    //         bob.setSearchKeywords("cleaning home");
    //         bob.setTags("dust vacuum");

    //         Providers charlie = new Providers();
    //         charlie.setCreatedAt(now);
    //         charlie.setName("Charlie Electricians");
    //         charlie.setEmail("charlie@example.com");
    //         charlie.setPhone("1122334455");
    //         charlie.setDescription("Licensed electricians for all electrical works.");
    //         charlie.setProfilePicUrl("https://example.com/charlie.jpg");
    //         charlie.setStatus(ProviderStatus.ACTIVE);
    //         charlie.setStreetName("Wall Street");
    //         charlie.setUnitNo("Unit 5C");
    //         charlie.setCity("Boston");
    //         charlie.setPostCode("02108");
    //         charlie.setAvgRating(new BigDecimal("4.8"));
    //         charlie.setReviewCount(20);
    //         charlie.setSearchKeywords("electrician wiring");
    //         charlie.setTags("power lights");

    //         // Save providers
    //         searchRepository.saveAll(Arrays.asList(alice, bob, charlie));

    //         // --- Services ---
    //         Services s1 = new Services(null, alice, "Plumbing", new BigDecimal("50.00"));
    //         Services s2 = new Services(null, bob, "Cleaning", new BigDecimal("30.00"));
    //         Services s3 = new Services(null, charlie, "Electrical", new BigDecimal("70.00"));

    //         servicesRepository.saveAll(Arrays.asList(s1, s2, s3));
    //     }
    // }
}
