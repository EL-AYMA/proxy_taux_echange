package com.proxy.exchangerate.consumer;

import com.proxy.exchangerate.model.ExchangeRate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "${kafka.topic.exchange-rate}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(ExchangeRate rate) {
        log.info(" Message reçu depuis Kafka :");
        log.info("   Base : {}", rate.getBaseCurrency());
        log.info("   EUR : {}", rate.getRates().get("EUR"));
        log.info("   GBP : {}", rate.getRates().get("GBP"));
        log.info("   Timestamp : {}", rate.getTimestamp());
    }
}