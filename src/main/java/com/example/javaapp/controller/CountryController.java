package com.example.javaapp.controller;
import com.example.javaapp.model.Country;
import com.example.javaapp.service.CountryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/countries")
@CrossOrigin
public class CountryController {

    private final CountryService service;

    public CountryController(CountryService service) {
        this.service = service;
    }

    @GetMapping
    public List<Country> getCountries() {
        return service.getCountries();
    }

    @GetMapping("/search")
    public List<Country> search(@RequestParam String q) {
        return service.search(q);
    }
}