package com.proxy.exchangerate.service;

import com.proxy.exchangerate.model.ExchangeRate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, ExchangeRate> kafkaTemplate;

    @Value("${kafka.topic.exchange-rate}")
    private String topic;

    public void publish(ExchangeRate rate) {
        kafkaTemplate.send(topic, rate.getBaseCurrency(), rate);
        log.info(" Publié sur Kafka topic '{}' : {}", topic, rate.getBaseCurrency());
    }
}