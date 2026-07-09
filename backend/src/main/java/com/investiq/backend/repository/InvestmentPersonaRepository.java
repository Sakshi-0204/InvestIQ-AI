package com.investiq.backend.repository;

import com.investiq.backend.entity.InvestmentPersona;
import com.investiq.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InvestmentPersonaRepository extends JpaRepository<InvestmentPersona, Long> {

    Optional<InvestmentPersona> findByUser(User user);

    boolean existsByUser(User user);
}