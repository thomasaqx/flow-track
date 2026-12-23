package io.github.thomasaqx.flow.ledger.infrastructure.persistence.account;

import io.github.thomasaqx.flow.TestcontainersConfiguration;
import io.github.thomasaqx.flow.ledger.domain.account.Account;
import io.github.thomasaqx.flow.ledger.domain.account.AccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class AccountRepositoryAdapterTests {

    @Autowired
    AccountRepository accounts;

    @Test
    void savesAndLoadsAnAccount() {
        Account opened = Account.open("Nubank");

        accounts.save(opened);
        Optional<Account> loaded = accounts.findById(opened.getId());

        assertThat(loaded).isPresent();
        assertThat(loaded.get()).isEqualTo(opened);
        assertThat(loaded.get().getName()).isEqualTo("Nubank");
        assertThat(loaded.get().getCreatedAt()).isEqualTo(opened.getCreatedAt());
    }

    @Test
    void returnsEmptyWhenAccountDoesNotExist() {
        Optional<Account> loaded = accounts.findById(UUID.randomUUID());

        assertThat(loaded).isEmpty();
    }
}
