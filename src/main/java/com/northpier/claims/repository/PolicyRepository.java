package com.northpier.claims.repository;

import java.util.Optional;

import com.northpier.claims.domain.Policy;

public interface PolicyRepository {

    Optional<Policy> findByPolicyNumber(String policyNumber);
}
