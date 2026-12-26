package com.enterprise.Cart._Service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    @Value("${product.service.base-url}")
    private String productUrl;
    @Bean
    public RestClient restClient(){
        return RestClient.builder()
                .baseUrl(productUrl)
                .build();
    }



}
