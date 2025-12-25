package com.testproject.paymentservice.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                // URL fictive Stripe  PayPal sandbox
                .baseUrl("https://fake-payment-provider.com")
                .build();
    }
}
