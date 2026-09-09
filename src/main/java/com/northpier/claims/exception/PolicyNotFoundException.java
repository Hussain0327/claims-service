package com.northpier.claims.exception;

public class PolicyNotFoundException extends RuntimeException {

    public PolicyNotFoundException(String id) {
        super("Policy not found: " + id);
    }
}
