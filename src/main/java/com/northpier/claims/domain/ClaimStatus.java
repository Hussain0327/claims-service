package com.northpier.claims.domain;

/** Lifecycle of a claim. See docs/business-rules.md for the allowed order. */
public enum ClaimStatus {
    OPEN,
    UNDER_REVIEW,
    APPROVED,
    DENIED,
    PAID,
    CLOSED
}
