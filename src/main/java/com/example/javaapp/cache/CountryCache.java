package com.example.javaapp.cache;
import com.example.javaapp.model.Country;

import java.time.Instant;
import java.util.List;

public class CountryCache {

    private List<Country> countries;
    private Instant lastFetch;

    public List<Country> getCountries() {
        return countries;
    }

    public void setCountries(List<Country> countries) {
        this.countries = countries;
        this.lastFetch = Instant.now();
    }

    public boolean isExpired() {
        if (lastFetch == null) return true;
        return Instant.now().minusSeconds(600).isAfter(lastFetch); // 10 minutes
    }
}