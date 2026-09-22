package com.northpier.claims.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.northpier.claims.domain.Claim;
import com.northpier.claims.domain.ClaimStatus;
import com.northpier.claims.service.ClaimService;
import com.northpier.claims.web.dto.ClaimResponse;
import com.northpier.claims.web.dto.FileClaimRequest;
import com.northpier.claims.web.dto.StatusUpdateRequest;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClaimResponse fileClaim(@RequestBody FileClaimRequest request) {
        Claim claim = claimService.fileClaim(request.policyNumber(), request.claimantName(),
                request.lossType(), request.lossDate(), request.lossAmount());
        return ClaimResponse.from(claim);
    }

    @GetMapping("/{id}")
    public ClaimResponse getClaim(@PathVariable String id) {
        return ClaimResponse.from(claimService.getClaim(id));
    }

    @GetMapping
    public List<ClaimResponse> listClaims(@RequestParam(required = false) String status) {
        ClaimStatus filter = status == null ? null : ClaimStatus.valueOf(status);
        return claimService.listClaims(filter).stream()
                .map(ClaimResponse::from)
                .toList();
    }

    @PatchMapping("/{id}/status")
    public ClaimResponse updateStatus(@PathVariable String id, @RequestBody StatusUpdateRequest request) {
        return ClaimResponse.from(claimService.updateStatus(id, request.status()));
    }
}
