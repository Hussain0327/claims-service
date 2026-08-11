package com.northpier.claims.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.northpier.claims.domain.Policy;

/**
 * Stand-in for the policy administration system. Seeded with a few sample
 * policies so the service can run locally without any other system.
 */
@Repository
public class InMemoryPolicyRepository implements PolicyRepository {

    private final Map<String, Policy> policies = new HashMap<>();

    public InMemoryPolicyRepository() {
        add(new Policy("HO-100234", "Elena Marsh", "FL",
                LocalDate.of(2026, 3, 1), LocalDate.of(2027, 3, 1),
                new BigDecimal("400000"), new BigDecimal("1000"), new BigDecimal("2")));
        add(new Policy("HO-100871", "Tom Reyes", "TX",
                LocalDate.of(2026, 6, 15), LocalDate.of(2027, 6, 15),
                new BigDecimal("250000"), new BigDecimal("2500"), new BigDecimal("1")));
        add(new Policy("HO-101455", "Grace Lin", "NJ",
                LocalDate.of(2026, 1, 10), LocalDate.of(2027, 1, 10),
                new BigDecimal("600000"), new BigDecimal("1000"), new BigDecimal("5")));
        add(new Policy("HO-102003", "Andre Whitfield", "SC",
                LocalDate.of(2026, 9, 1), LocalDate.of(2027, 9, 1),
                new BigDecimal("320000"), new BigDecimal("500"), new BigDecimal("2")));
    }

    private void add(Policy policy) {
        policies.put(policy.policyNumber(), policy);
    }

    @Override
    public Optional<Policy> findByPolicyNumber(String policyNumber) {
        return Optional.ofNullable(policies.get(policyNumber));
    }
}
