package com.proxy.exchangerate.service;

import com.proxy.exchangerate.model.ExchangeRate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExchangeRateService {

    private final KafkaProducerService kafkaProducerService;
    private final ElasticsearchService elasticsearchService;
    private final RestTemplate restTemplate;

    @Value("${exchange.api.url}")
    private String apiUrl;

    // S'exécute toutes les 30 secondes
    @Scheduled(fixedRateString = "${scheduling.interval}")
    public void fetchAndPublish() {
        try {
            log.info("📡 Appel API externe : {}", apiUrl);

            ExchangeRate rate = restTemplate.getForObject(apiUrl, ExchangeRate.class);

            if (rate != null) {
                log.info(" Taux récupérés pour : {}", rate.getBaseCurrency());

                // Publier sur Kafka
                kafkaProducerService.publish(rate);

                // Stocker dans Elasticsearch
                elasticsearchService.save(rate);
            }

        } catch (Exception e) {
            log.error(" Erreur lors de la récupération des taux : {}", e.getMessage());
        }
    }
}