package io.github.thomasaqx.flow.ledger.infrastructure.persistence.account;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

// Maps the database table in code
@Entity
@Table(name = "account")
public class AccountJpaEntity {
    @Id
    private UUID id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "created_at")
    private Instant createdAt;

    protected AccountJpaEntity() {
    }

    public AccountJpaEntity(UUID id, String name, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
