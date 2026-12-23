package io.github.thomasaqx.flow.ledger.infrastructure.persistence.transaction;

import io.github.thomasaqx.flow.TestcontainersConfiguration;
import io.github.thomasaqx.flow.ledger.domain.account.Account;
import io.github.thomasaqx.flow.ledger.domain.account.AccountRepository;
import io.github.thomasaqx.flow.ledger.domain.Money;
import io.github.thomasaqx.flow.ledger.domain.transaction.Transaction;
import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionRepository;
import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class TransactionRepositoryAdapterTests {

    @Autowired
    AccountRepository accounts;

    @Autowired
    TransactionRepository transactions;

    @Test
    void savesAndLoadsATransaction() {
        Account account = Account.open("Nubank");
        accounts.save(account);
        Transaction created = Transaction.create(account.getId(), Money.of("55.90"),
                TransactionType.DEBIT, LocalDate.of(2026, 12, 10), "NETFLIX.COM");

        transactions.save(created);
        Optional<Transaction> loaded = transactions.findById(created.getId());

        assertThat(loaded).isPresent();
        assertThat(loaded.get()).isEqualTo(created);
        assertThat(loaded.get().getAccountId()).isEqualTo(account.getId());
        assertThat(loaded.get().getAmount()).isEqualTo(Money.of("55.90"));
        assertThat(loaded.get().getType()).isEqualTo(TransactionType.DEBIT);
        assertThat(loaded.get().getOccurredAt()).isEqualTo(LocalDate.of(2026, 12, 10));
        assertThat(loaded.get().getDescription()).isEqualTo("NETFLIX.COM");
    }

    @Test
    void savesATransactionWithoutDescription() {
        Account account = Account.open("Nubank");
        accounts.save(account);
        Transaction created = Transaction.create(account.getId(), Money.of("10.00"),
                TransactionType.CREDIT, LocalDate.of(2026, 12, 10), null);

        transactions.save(created);

        assertThat(transactions.findById(created.getId()))
                .hasValueSatisfying(t -> assertThat(t.getDescription()).isNull());
    }

    @Test
    void rejectsTransactionOfAnAccountThatDoesNotExist() {
        Transaction orphan = Transaction.create(UUID.randomUUID(), Money.of("10.00"),
                TransactionType.DEBIT, LocalDate.of(2026, 12, 10), "PIX");

        assertThatThrownBy(() -> transactions.save(orphan))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void returnsEmptyWhenTransactionDoesNotExist() {
        assertThat(transactions.findById(UUID.randomUUID())).isEmpty();
    }
}
