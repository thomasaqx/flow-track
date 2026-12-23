package io.github.thomasaqx.flow.ledger.domain.transaction;

import io.github.thomasaqx.flow.ledger.domain.Money;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Transaction {
    private final UUID id;
    private final UUID accountId;
    private final Money amount;
    private final TransactionType type;
    private final LocalDate occurredAt;
    private final String description;

    private Transaction(UUID id, UUID accountId, Money amount, TransactionType type, LocalDate occurredAt, String description) {
        this.id = id;
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
        this.occurredAt = occurredAt;
        this.description = description;
    }

    public static Transaction create(UUID accountId, Money amount, TransactionType type, LocalDate occurredAt, String description) {
        if (accountId == null) {
            throw new IllegalArgumentException("Account id is required");
        }

        if (amount == null || !amount.isPositive()) {
            throw new IllegalArgumentException("Amount must be more than 0");
        }
        if (type == null) {
            throw new IllegalArgumentException("Type is required");
        }
        if (occurredAt == null) {
            throw new IllegalArgumentException("Occurred date is required");
        }
        if (description != null && description.isBlank()) {
            description = null;
        }

        var id = UUID.randomUUID();
        return new Transaction(id, accountId, amount, type, occurredAt, description);
    }

    public static Transaction restore(UUID id, UUID accountId, Money amount, TransactionType type, LocalDate occurredAt, String description) {
        return new Transaction(id, accountId, amount, type, occurredAt, description);
    }


    public UUID getId() {
        return id;
    }

    public UUID getAccountId() {
        return accountId;
    }

    public Money getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public LocalDate getOccurredAt() {
        return occurredAt;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Transaction that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
