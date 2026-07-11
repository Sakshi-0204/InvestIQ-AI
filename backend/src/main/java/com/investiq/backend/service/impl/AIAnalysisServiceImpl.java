package com.investiq.backend.service.impl;

import com.investiq.backend.config.GroqConfig;
import com.investiq.backend.service.AIAnalysisService;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class AIAnalysisServiceImpl implements AIAnalysisService {

    private final GroqConfig groqConfig;
    private final RestTemplate restTemplate = new RestTemplate();

    public AIAnalysisServiceImpl(GroqConfig groqConfig) {
        this.groqConfig = groqConfig;
    }

    @Override
    public String analyzeCompany(String companyData) {

        String prompt = """
                You are an AI Investment Committee.

                Analyze the following company.

                Company Information:
                %s

                Generate your response in this exact order:

                CEO:
                Discuss business growth, innovation, competitive advantage and future opportunities.

                CFO:
                Discuss revenue, profitability, cash flow and financial strength.

                Risk Analyst:
                Discuss business risks, competitors, debt, regulations and weaknesses.

                Economist:
                Discuss macroeconomic conditions, inflation, interest rates and industry outlook.

                Moderator:
                Summarize the discussion and explain whether this company appears suitable for different types of investors.

                Do NOT give Buy or Sell advice.
                """.formatted(companyData);

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(groqConfig.getApiKey());
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = Map.of(
                "model", "llama-3.3-70b-versatile",
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content", prompt
                        )
                ),
                "temperature", 0.5
        );

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(body, headers);

        String response = restTemplate.postForObject(
                groqConfig.getApiUrl(),
                entity,
                String.class
        );

        JSONObject json = new JSONObject(response);

        JSONArray choices = json.getJSONArray("choices");

        return choices
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content");
    }
}