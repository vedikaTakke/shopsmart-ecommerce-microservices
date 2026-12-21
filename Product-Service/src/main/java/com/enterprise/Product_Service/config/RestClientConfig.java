package com.enterprise.Product_Service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig  {
    @Value("${inventory.service.base-url}")
    private String inventoryUrl;
    @Bean
    public RestClient restClient(){
        return RestClient.builder()
                .baseUrl(inventoryUrl)
                .build();
    }
}
