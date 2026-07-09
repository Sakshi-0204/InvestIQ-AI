package com.investiq.backend.dto;

import com.investiq.backend.entity.InvestmentExperience;
import com.investiq.backend.entity.InvestmentHorizon;
import com.investiq.backend.entity.RiskAppetite;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class InvestmentPersonaRequest {

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 100, message = "Age cannot exceed 100")
    private Integer age;

    @NotBlank(message = "Occupation is required")
    private String occupation;

    @NotNull(message = "Investment experience is required")
    private InvestmentExperience investmentExperience;

    @NotNull(message = "Monthly investment is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Monthly investment must be greater than 0")
    private BigDecimal monthlyInvestment;

    @NotNull(message = "Risk appetite is required")
    private RiskAppetite riskAppetite;

    @NotNull(message = "Investment horizon is required")
    private InvestmentHorizon investmentHorizon;

    @NotBlank(message = "Financial goal is required")
    private String financialGoal;

    public InvestmentPersonaRequest() {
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