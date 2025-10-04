package com.group24.controller;

import com.group24.dto.ProviderSearchDTO;
import com.group24.service.SearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/providers/search")
    public List<ProviderSearchDTO> searchProviders(
            @RequestParam String keyword,
            @RequestParam String city,
            @RequestParam(required = false) String sortBy, // "rating", "price"
            @RequestParam(required = false) String order   // "asc", "desc"
    ) {
        return searchService.searchProviders(keyword, city, sortBy, order);
    }




    // @PostMapping("/populate")
    // public String populateBaseData() {
    //     searchService.populateBaseData();
    //     return "Dummy providers and services have been inserted into the database!";
    // }
}
