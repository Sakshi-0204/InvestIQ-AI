package com.investiq.backend.controller;

import com.investiq.backend.dto.InvestmentPersonaRequest;
import com.investiq.backend.dto.InvestmentPersonaResponse;
import com.investiq.backend.service.InvestmentPersonaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/persona")
public class InvestmentPersonaController {

    private final InvestmentPersonaService investmentPersonaService;

    public InvestmentPersonaController(InvestmentPersonaService investmentPersonaService) {
        this.investmentPersonaService = investmentPersonaService;
    }

    @PostMapping
    public InvestmentPersonaResponse createPersona(
            Principal principal,
            @Valid @RequestBody InvestmentPersonaRequest request) {

        return investmentPersonaService.createPersona(principal.getName(), request);
    }

    @GetMapping
    public InvestmentPersonaResponse getPersona(Principal principal) {

        return investmentPersonaService.getPersona(principal.getName());
    }

    @PutMapping
    public InvestmentPersonaResponse updatePersona(
            Principal principal,
            @Valid @RequestBody InvestmentPersonaRequest request) {

        return investmentPersonaService.updatePersona(principal.getName(), request);
    }
}