package com.investiq.backend.controller;

import com.investiq.backend.service.AIAnalysisService;
import com.investiq.backend.service.CompanyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIAnalysisController {

    private final CompanyService companyService;
    private final AIAnalysisService aiAnalysisService;

    public AIAnalysisController(CompanyService companyService,
                                AIAnalysisService aiAnalysisService) {
        this.companyService = companyService;
        this.aiAnalysisService = aiAnalysisService;
    }

    @GetMapping("/analyze/{symbol}")
    public String analyze(@PathVariable String symbol) {

        String companyData = companyService.getCompanyProfile(symbol);

        return aiAnalysisService.analyzeCompany(companyData);
    }
}