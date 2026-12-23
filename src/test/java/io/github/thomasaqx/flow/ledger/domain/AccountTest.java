package io.github.thomasaqx.flow.ledger.domain;

import io.github.thomasaqx.flow.ledger.domain.account.Account;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class AccountTest {

    @Test
    void openAccount() {
        // Act
        Account account = Account.open("Nubank");

        // Assert
        assertThat(account.getId()).isNotNull();
        assertThat(account.getName()).isEqualTo("Nubank");
        assertThat(account.getCreatedAt()).isNotNull();
    }

    @Test
    void rejectsBlankName() {
        // Act + Assert
        assertThatThrownBy(() -> Account.open("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsNameLongerThan100Characters() {
        // Act + Assert
        assertThatThrownBy(() -> Account.open("a".repeat(101)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void acceptsNameWithExactly100Characters() {
        // Act
        Account account = Account.open("a".repeat(100));
        // Assert
        assertThat(account.getName()).hasSize(100);

    }

    @Test
    void accountsWithSameNameAreDifferent() {
        // Arrange
        Account account0 = Account.open("Nubank");
        Account account1 = Account.open("Nubank");
        Set<Account> AcccountSet = new HashSet<>();

        // Act
        AcccountSet.add(account0);
        AcccountSet.add(account1);

        // Assert
        assertThat(AcccountSet.size()).isEqualTo(2);
    }

    @Test
    void restoreKeepsIdNameAndCreatedAt() {
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.parse("2026-12-01T10:00:00Z");

        Account account = Account.restore(id, "Nubank", createdAt);

        assertThat(account.getId()).isEqualTo(id);
        assertThat(account.getName()).isEqualTo("Nubank");
        assertThat(account.getCreatedAt()).isEqualTo(createdAt);
    }

    @Test
    void sameAccountLoadedTwiceIsEqual() {
        Account opened = Account.open("Nubank");

        Account loaded = Account.restore(opened.getId(), opened.getName(), opened.getCreatedAt());

        assertThat(loaded).isEqualTo(opened);
        assertThat(loaded.hashCode()).isEqualTo(opened.hashCode());
    }

    @Test
    void accountsWithSameIdAreEqualEvenIfNameChanged() {
        Account opened = Account.open("Nubank");

        Account renamed = Account.restore(opened.getId(), "Nubank PJ", opened.getCreatedAt());

        assertThat(renamed).isEqualTo(opened);
    }
}
