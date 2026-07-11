package com.investiq.backend.service.impl;

import com.investiq.backend.dto.InvestmentPersonaRequest;
import com.investiq.backend.dto.InvestmentPersonaResponse;
import com.investiq.backend.entity.InvestmentPersona;
import com.investiq.backend.entity.User;
import com.investiq.backend.repository.InvestmentPersonaRepository;
import com.investiq.backend.repository.UserRepository;
import com.investiq.backend.service.InvestmentPersonaService;

import org.springframework.stereotype.Service;

@Service
public class InvestmentPersonaServiceImpl implements InvestmentPersonaService {

    private final InvestmentPersonaRepository investmentPersonaRepository;
    private final UserRepository userRepository;

    public InvestmentPersonaServiceImpl(InvestmentPersonaRepository investmentPersonaRepository,
                                        UserRepository userRepository) {
        this.investmentPersonaRepository = investmentPersonaRepository;
        this.userRepository = userRepository;
    }

    @Override
    public InvestmentPersonaResponse createPersona(String email, InvestmentPersonaRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (investmentPersonaRepository.existsByUser(user)) {
            throw new RuntimeException("Investment Persona already exists.");
        }

        InvestmentPersona persona = new InvestmentPersona();

        persona.setAge(request.getAge());
        persona.setOccupation(request.getOccupation());
        persona.setInvestmentExperience(request.getInvestmentExperience());
        persona.setMonthlyInvestment(request.getMonthlyInvestment());
        persona.setRiskAppetite(request.getRiskAppetite());
        persona.setInvestmentHorizon(request.getInvestmentHorizon());
        persona.setFinancialGoal(request.getFinancialGoal());
        persona.setUser(user);

        InvestmentPersona savedPersona = investmentPersonaRepository.save(persona);

        return mapToResponse(savedPersona);
    }

    @Override
    public InvestmentPersonaResponse getPersona(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        InvestmentPersona persona = investmentPersonaRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Investment Persona not found"));

        return mapToResponse(persona);
    }

    @Override
    public InvestmentPersonaResponse updatePersona(String email, InvestmentPersonaRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        InvestmentPersona persona = investmentPersonaRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Investment Persona not found"));

        persona.setAge(request.getAge());
        persona.setOccupation(request.getOccupation());
        persona.setInvestmentExperience(request.getInvestmentExperience());
        persona.setMonthlyInvestment(request.getMonthlyInvestment());
        persona.setRiskAppetite(request.getRiskAppetite());
        persona.setInvestmentHorizon(request.getInvestmentHorizon());
        persona.setFinancialGoal(request.getFinancialGoal());

        InvestmentPersona updatedPersona = investmentPersonaRepository.save(persona);

        return mapToResponse(updatedPersona);
    }

    private InvestmentPersonaResponse mapToResponse(InvestmentPersona persona) {

        InvestmentPersonaResponse response = new InvestmentPersonaResponse();

        response.setId(persona.getId());
        response.setAge(persona.getAge());
        response.setOccupation(persona.getOccupation());
        response.setInvestmentExperience(persona.getInvestmentExperience());
        response.setMonthlyInvestment(persona.getMonthlyInvestment());
        response.setRiskAppetite(persona.getRiskAppetite());
        response.setInvestmentHorizon(persona.getInvestmentHorizon());
        response.setFinancialGoal(persona.getFinancialGoal());

        return response;
    }
}