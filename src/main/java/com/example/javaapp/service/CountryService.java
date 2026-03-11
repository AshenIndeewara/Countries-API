package com.example.javaapp.service;

import com.example.javaapp.cache.CountryCache;
import com.example.javaapp.model.Country;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CountryService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final CountryCache cache = new CountryCache();

    private static final String API =
            "https://restcountries.com/v3.1/all?fields=name,capital,region,population,flags";

    public List<Country> getCountries() {

        if (!cache.isExpired() && cache.getCountries() != null) {
            return cache.getCountries();
        }

        List<Map<String, Object>> response =
                restTemplate.getForObject(API, List.class);

        System.out.println("Total countries received: " + response.size());

        List<Country> countries = response.stream().map(c -> {

            // NAME
            Map nameMap = (Map) c.get("name");
            String name = nameMap != null ? (String) nameMap.get("common") : "Unknown";

            // CAPITAL (SAFE)
            List capitals = (List) c.get("capital");
            String capital = "N/A";

            if (capitals != null && !capitals.isEmpty()) {
                capital = capitals.get(0).toString();
            }

            // REGION
            String region = (String) c.getOrDefault("region", "Unknown");

            // POPULATION
            Number populationNum = (Number) c.getOrDefault("population", 0);
            long population = populationNum.longValue();

            // FLAG
            Map flags = (Map) c.get("flags");
            String flag = "";

            if (flags != null) {
                flag = (String) flags.get("png");
            }

            return new Country(name, capital, region, population, flag);

        }).collect(Collectors.toList());

        System.out.println("Total processed countries: " + countries.size());

        cache.setCountries(countries);

        return countries;
    }

    public List<Country> search(String query) {

        System.out.println("Searching countries for: " + query);

        return getCountries().stream()
                .filter(c -> c.getName().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }
}