package com.northpier.claims.exception;

/** Thrown when a claim fails a business validation rule. */
public class InvalidClaimException extends RuntimeException {

    public InvalidClaimException(String message) {
        super(message);
    }
}
