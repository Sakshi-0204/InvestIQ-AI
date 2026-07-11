package com.investiq.backend.controller;

import com.investiq.backend.service.CompanyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping("/{symbol}")
    public String getCompany(@PathVariable String symbol) {
        return companyService.getCompanyProfile(symbol);
    }
}