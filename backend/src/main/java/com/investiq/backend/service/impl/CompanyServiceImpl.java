package com.investiq.backend.service.impl;

import com.investiq.backend.config.FmpConfig;
import com.investiq.backend.service.CompanyService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final RestClient restClient;
    private final FmpConfig fmpConfig;

    public CompanyServiceImpl(RestClient restClient, FmpConfig fmpConfig) {
        this.restClient = restClient;
        this.fmpConfig = fmpConfig;
    }

    @Override
    public String getCompanyProfile(String symbol) {

        String url = "/profile?symbol=" + symbol +
                "&apikey=" + fmpConfig.getApiKey();

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(String.class);
    }
}