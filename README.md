# claims-service

Claims intake and payout service for Northpier Insurance homeowners policies.

> Northpier Insurance is a fictional company. This is a practice codebase. It has
> known defects and missing features, and each one is written up in `tickets/`.

## What it does

- Accepts a new claim against a policy (`POST /api/claims`)
- Returns one claim or a list of claims (`GET /api/claims/{id}`, `GET /api/claims`)
- Moves a claim through its lifecycle (`PATCH /api/claims/{id}/status`)
- Works out the payout when a claim is approved

Business rules live in [docs/business-rules.md](docs/business-rules.md). When the code and
that document disagree, the document is right and the code has a bug.

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer

## Run it

```bash
mvn test              # run the unit tests
mvn spring-boot:run   # start the service on http://localhost:8080
```

## Try it

Sample policies are seeded in `InMemoryPolicyRepository`: `HO-100234`, `HO-100871`,
`HO-101455`, `HO-102003`. Data is held in memory and is lost on restart.

```bash
# File a claim
curl -s -X POST localhost:8080/api/claims \
  -H 'Content-Type: application/json' \
  -d '{"policyNumber":"HO-100234","claimantName":"Elena Marsh","lossType":"WATER","lossDate":"2026-10-05","lossAmount":5000}'

# Fetch it
curl -s localhost:8080/api/claims/CLM-000001

# Approve it
curl -s -X PATCH localhost:8080/api/claims/CLM-000001/status \
  -H 'Content-Type: application/json' -d '{"status":"APPROVED"}'

# List claims
curl -s localhost:8080/api/claims
```

## Layout

| Package      | Responsibility                                      |
|--------------|-----------------------------------------------------|
| `web`        | HTTP endpoints, request and response shapes, errors |
| `service`    | Business logic: validation, payout, claim lifecycle |
| `repository` | Storage (in memory for now)                         |
| `domain`     | Claim, Policy, and their enums                      |
| `config`     | Spring configuration                                |

## Working here

Read [CONTRIBUTING.md](CONTRIBUTING.md) before you pick up a ticket.
