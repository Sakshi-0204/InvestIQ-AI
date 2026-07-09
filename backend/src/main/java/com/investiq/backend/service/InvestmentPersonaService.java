package com.investiq.backend.service;

import com.investiq.backend.dto.InvestmentPersonaRequest;
import com.investiq.backend.dto.InvestmentPersonaResponse;

public interface InvestmentPersonaService {

    InvestmentPersonaResponse createPersona(String email, InvestmentPersonaRequest request);

    InvestmentPersonaResponse getPersona(String email);

    InvestmentPersonaResponse updatePersona(String email, InvestmentPersonaRequest request);
}