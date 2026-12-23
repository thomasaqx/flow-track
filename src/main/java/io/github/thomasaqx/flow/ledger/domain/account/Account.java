package io.github.thomasaqx.flow.ledger.domain.account;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.UUID;

public class Account {

    private static final int MAX_NAME_LENGTH = 100;

    private final UUID id;


    private final String name;
    private final Instant createdAt;

    private Account(UUID id, String name, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
    }


    public static Account open(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Account name cannot be null or blank");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("Account name cannot be longer than " + MAX_NAME_LENGTH + " characters");
        }
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now().truncatedTo(ChronoUnit.MICROS);
        return new Account(id, name, createdAt);
    }

    public static Account restore (UUID id, String name, Instant createdAt){
        return new Account(id, name, createdAt);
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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Account account)) return false;
        return Objects.equals(id, account.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
