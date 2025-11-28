package com.example.prueba.config;

import java.net.URL;
import java.security.MessageDigest;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.placetopay.java_placetopay.PlaceToPay;

@Configuration
public class PlacetoPayConfig {

    @Value("${placetopay.login}")
    private String login;

    @Value("${placetopay.trankey}")
    private String tranKey;

    @Value("${placetopay.baseUrl}")
    private String baseUrl;

    @Value("${placetopay.secretKey}")
    private String secretKey;

    @Bean
    public PlaceToPay placetoPayClient() throws Exception {
        return new PlaceToPay(login, secretKey, new URL(baseUrl));
    }
}
