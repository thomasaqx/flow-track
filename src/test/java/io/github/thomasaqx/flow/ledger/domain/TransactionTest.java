package io.github.thomasaqx.flow.ledger.domain;

import io.github.thomasaqx.flow.ledger.domain.transaction.Transaction;
import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class TransactionTest {

    @Test
    void createsTransaction() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Money amount = Money.of("55.90");
        LocalDate occurredAt = LocalDate.of(2026, 12, 10);
        String description = "NETFLIX.COM";
        var type = TransactionType.DEBIT;

        // Act
        Transaction transaction = Transaction.create(accountId, amount, type, occurredAt, description);

        // Assert
        assertThat(transaction.getId()).isNotNull();
        assertThat(transaction.getAccountId()).isEqualTo(accountId);
        assertThat(transaction.getAmount()).isEqualTo(amount);
        assertThat(transaction.getType()).isEqualTo(type);
        assertThat(transaction.getOccurredAt()).isEqualTo(occurredAt);
        assertThat(transaction.getDescription()).isEqualTo(description);
    }

    @Test
    void rejectsZeroAmount() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Money amount = Money.of("0");
        LocalDate occurredAt = LocalDate.of(2026, 12, 10);
        String description = "NETFLIX.COM";
        var type = TransactionType.DEBIT;

        // Act + Assert
        assertThatThrownBy(() -> Transaction.create(accountId, amount, type, occurredAt, description))
                .isInstanceOf(IllegalArgumentException.class);

    }

    @Test
    void rejectsNegativeAmount() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Money amount = Money.of("-50.00");
        LocalDate occurredAt = LocalDate.of(2026, 12, 10);
        String description = "NETFLIX.COM";
        var type = TransactionType.DEBIT;

        // Act + Assert
        assertThatThrownBy(() -> Transaction.create(accountId, amount, type, occurredAt, description))
                .isInstanceOf(IllegalArgumentException.class);

    }

    private static final UUID ACCOUNT_ID = UUID.randomUUID();
    private static final Money AMOUNT = Money.of("55.90");
    private static final TransactionType TYPE = TransactionType.DEBIT;
    private static final LocalDate OCCURRED_AT = LocalDate.of(2026, 12, 10);

    @Test
    void rejectsNullAccountId() {
        assertThatThrownBy(() -> Transaction.create(null, AMOUNT, TYPE, OCCURRED_AT, "NETFLIX.COM"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Account id is required");
    }

    @Test
    void rejectsNullType() {
        assertThatThrownBy(() -> Transaction.create(ACCOUNT_ID, AMOUNT, null, OCCURRED_AT, "NETFLIX.COM"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Type is required");
    }

    @Test
    void rejectsNullOccurredAt() {
        assertThatThrownBy(() -> Transaction.create(ACCOUNT_ID, AMOUNT, TYPE, null, "NETFLIX.COM"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Occurred date is required");
    }

    @Test
    void acceptsMissingDescription() {
        Transaction transaction = Transaction.create(ACCOUNT_ID, AMOUNT, TYPE, OCCURRED_AT, null);

        assertThat(transaction.getDescription()).isNull();
    }

    @Test
    void treatsBlankDescriptionAsMissing() {
        Transaction transaction = Transaction.create(ACCOUNT_ID, AMOUNT, TYPE, OCCURRED_AT, "   ");

        assertThat(transaction.getDescription()).isNull();
    }
}
