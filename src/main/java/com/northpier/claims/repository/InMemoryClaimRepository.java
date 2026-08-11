package com.northpier.claims.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Repository;

import com.northpier.claims.domain.Claim;

@Repository
public class InMemoryClaimRepository implements ClaimRepository {

    private final Map<String, Claim> claims = new HashMap<>();
    private final AtomicInteger sequence = new AtomicInteger();

    @Override
    public String nextId() {
        return String.format("CLM-%06d", sequence.incrementAndGet());
    }

    @Override
    public Claim save(Claim claim) {
        claims.put(claim.getId(), claim);
        return claim;
    }

    @Override
    public Optional<Claim> findById(String id) {
        return Optional.ofNullable(claims.get(id));
    }

    @Override
    public List<Claim> findAll() {
        return new ArrayList<>(claims.values());
    }
}
