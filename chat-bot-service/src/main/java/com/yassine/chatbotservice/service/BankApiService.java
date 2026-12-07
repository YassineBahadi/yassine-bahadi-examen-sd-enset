package com.yassine.chatbotservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

/**
 * @author pc
 **/
@Service
public class BankApiService {

    private final RestClient restClient;

    public BankApiService() {
        this.restClient = RestClient.builder().build();
    }

    public String getBeneficiaries() {
        return restClient.get()
                .uri("http://localhost:8081/api/beneficiaries")
                .retrieve()
                .body(String.class);
    }

    public String getTransfers() {
        return restClient.get()
                .uri("http://localhost:8082/api/transfers")
                .retrieve()
                .body(String.class);
    }
}