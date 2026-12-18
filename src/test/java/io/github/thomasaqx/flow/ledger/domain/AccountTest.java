package io.github.thomasaqx.flow.ledger.domain;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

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

}


