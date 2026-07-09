package com.investiq.backend.dto;

import com.investiq.backend.entity.InvestmentExperience;
import com.investiq.backend.entity.InvestmentHorizon;
import com.investiq.backend.entity.RiskAppetite;

import java.math.BigDecimal;

public class InvestmentPersonaResponse {

    private Long id;
    private Integer age;
    private String occupation;
    private InvestmentExperience investmentExperience;
    private BigDecimal monthlyInvestment;
    private RiskAppetite riskAppetite;
    private InvestmentHorizon investmentHorizon;
    private String financialGoal;

    public InvestmentPersonaResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public InvestmentExperience getInvestmentExperience() {
        return investmentExperience;
    }

    public void setInvestmentExperience(InvestmentExperience investmentExperience) {
        this.investmentExperience = investmentExperience;
    }

    public BigDecimal getMonthlyInvestment() {
        return monthlyInvestment;
    }

    public void setMonthlyInvestment(BigDecimal monthlyInvestment) {
        this.monthlyInvestment = monthlyInvestment;
    }

    public RiskAppetite getRiskAppetite() {
        return riskAppetite;
    }

    public void setRiskAppetite(RiskAppetite riskAppetite) {
        this.riskAppetite = riskAppetite;
    }

    public InvestmentHorizon getInvestmentHorizon() {
        return investmentHorizon;
    }

    public void setInvestmentHorizon(InvestmentHorizon investmentHorizon) {
        this.investmentHorizon = investmentHorizon;
    }

    public String getFinancialGoal() {
        return financialGoal;
    }

    public void setFinancialGoal(String financialGoal) {
        this.financialGoal = financialGoal;
    }
}