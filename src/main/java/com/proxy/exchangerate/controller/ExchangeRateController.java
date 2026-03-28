package com.proxy.exchangerate.controller;

import com.proxy.exchangerate.model.ExchangeRate;
import com.proxy.exchangerate.repository.ExchangeRateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.StreamSupport;

@RestController
@RequestMapping("/api/rates")
@RequiredArgsConstructor
public class ExchangeRateController {

    private final ExchangeRateRepository repository;

    @GetMapping
    public List<ExchangeRate> getAllRates() {
        return StreamSupport
                .stream(repository.findAll().spliterator(), false)
                .toList();
    }

    @GetMapping("/latest")
    public ExchangeRate getLatest() {
        return StreamSupport
                .stream(repository.findAll().spliterator(), false)
                .reduce((first, second) -> second)
                .orElse(null);
    }
}