package com.proxy.exchangerate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Data
@Document(indexName = "exchange-rates")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExchangeRate {

    @Id
    private String id = UUID.randomUUID().toString();

    @JsonProperty("base")
    private String baseCurrency;

    @JsonProperty("rates")
    private Map<String, Double> rates;

    @Field(type = FieldType.Date)
    private LocalDateTime timestamp = LocalDateTime.now();
}