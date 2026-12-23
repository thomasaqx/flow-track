package io.github.thomasaqx.flow.ledger.infrastructure.persistence.transaction;

import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "transaction")
public class TransactionJpaEntity {
    @Id
    private UUID id;
    @Column(name = "account_id")
    private UUID accountId;
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    @Column(name = "occurred_at")
    private LocalDate occurredAt;
    private String description;

    protected TransactionJpaEntity() {
    }

    public TransactionJpaEntity(UUID id, UUID accountId, BigDecimal amount, TransactionType type, LocalDate occurredAt, String description) {
        this.id = id;
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
        this.occurredAt = occurredAt;
        this.description = description;
    }


    public UUID getId() {
        return id;
    }

    public UUID getAccountId() {
        return accountId;
    }

    public BigDecimal getAmount() {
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
}
