# How we work

## Picking up a ticket

1. Tickets are in `tickets/`. Take them in number order unless told otherwise.
2. Create a branch from `main` named after the ticket: `claims-101-negative-payout`.
3. Reproduce the problem first. Run the service and follow the steps in the ticket, or
   write a test that shows it. Do not change code until you have seen it fail.
4. Find the cause. `git log` and `git blame` tell you who wrote a line and why.
5. Write a test that fails because of the defect, then make it pass.
6. Run `mvn test`. Everything must be green.
7. Commit with the ticket id in the message: `CLAIMS-101: Never pay a negative amount`.
8. Open a pull request using the template below and ask for review.

## Definition of done

- Every acceptance criterion in the ticket is met.
- New behavior has a test. A bug fix has a test that would have caught the bug.
- `mvn test` passes.
- No unrelated changes in the diff.
- If a business rule changed, `docs/business-rules.md` is updated in the same PR.

## Pull request template

```
CLAIMS-000: Short title

What changed
- ...

Why
- ...

How I tested it
- ...

Anything the reviewer should look at closely
- ...
```

## Code conventions

- Money is always `BigDecimal`, never `double` or `float`.
- Business rules belong in `service`. Controllers translate HTTP and nothing else.
- Use constructor injection. No field injection.
- Throw a specific exception from `exception/` and map it in `GlobalExceptionHandler`.
- Use the injected `Clock` for the current date or time so tests can control it.
