package com.investiq.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "investment_persona")
public class InvestmentPersona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 100, message = "Age cannot exceed 100")
    private Integer age;

    @NotBlank(message = "Occupation is required")
    @Column(nullable = false)
    private String occupation;

    @NotNull(message = "Investment experience is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvestmentExperience investmentExperience;

    @NotNull(message = "Monthly investment amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Monthly investment must be greater than 0")
    @Column(nullable = false)
    private BigDecimal monthlyInvestment;

    @NotNull(message = "Risk appetite is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RiskAppetite riskAppetite;

    @NotNull(message = "Investment horizon is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvestmentHorizon investmentHorizon;

    @NotBlank(message = "Financial goal is required")
    @Column(nullable = false)
    private String financialGoal;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    public InvestmentPersona() {
    }

    public InvestmentPersona(Integer age,
                             String occupation,
                             InvestmentExperience investmentExperience,
                             BigDecimal monthlyInvestment,
                             RiskAppetite riskAppetite,
                             InvestmentHorizon investmentHorizon,
                             String financialGoal,
                             User user) {
        this.age = age;
        this.occupation = occupation;
        this.investmentExperience = investmentExperience;
        this.monthlyInvestment = monthlyInvestment;
        this.riskAppetite = riskAppetite;
        this.investmentHorizon = investmentHorizon;
        this.financialGoal = financialGoal;
        this.user = user;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}