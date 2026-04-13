package com.proxy.exchangerate.service;

import com.proxy.exchangerate.model.ExchangeRate;
import com.proxy.exchangerate.repository.ExchangeRateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ElasticsearchService {

    private final ExchangeRateRepository repository;

    public void save(ExchangeRate rate) {
        repository.save(rate);
        log.info(" Sauvegardé dans Elasticsearch : {}", rate.getId());
    }
}