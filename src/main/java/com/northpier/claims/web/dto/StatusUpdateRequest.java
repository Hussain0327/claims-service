package com.northpier.claims.web.dto;

import com.northpier.claims.domain.ClaimStatus;

public record StatusUpdateRequest(ClaimStatus status) {
}
