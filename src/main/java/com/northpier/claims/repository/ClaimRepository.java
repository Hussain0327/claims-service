package com.northpier.claims.repository;

import java.util.List;
import java.util.Optional;

import com.northpier.claims.domain.Claim;

public interface ClaimRepository {

    /** Returns the next unused claim id, for example CLM-000042. */
    String nextId();

    Claim save(Claim claim);

    Optional<Claim> findById(String id);

    List<Claim> findAll();
}
