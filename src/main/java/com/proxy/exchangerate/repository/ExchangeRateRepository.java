package com.proxy.exchangerate.repository;

import com.proxy.exchangerate.model.ExchangeRate;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExchangeRateRepository extends ElasticsearchRepository<ExchangeRate, String> {
}