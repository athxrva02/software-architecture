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
}
