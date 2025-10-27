package edu.itba.class11.exchange.domain.config;

import lombok.Builder;

@Builder
public record ExchangeApiConfigItem(String apiKey, String name, String baseUrl) {

}
