package io.github.thomasaqx.flow.ledger.infrastructure.persistence.transaction;

import io.github.thomasaqx.flow.ledger.domain.Money;
import io.github.thomasaqx.flow.ledger.domain.transaction.Transaction;
import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

// Implements the domain behavior
@Repository
public class TransactionJpaAdapter implements TransactionRepository {
    private final TransactionJpaRepository jpa;

    public TransactionJpaAdapter(TransactionJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void save(Transaction transaction) {
        var entity = new TransactionJpaEntity(transaction.getId(), transaction.getAccountId(),
                transaction.getAmount().amount(), transaction.getType(),
                transaction.getOccurredAt(), transaction.getDescription());
        jpa.save(entity);
    }

    @Override
    public Optional<Transaction> findById(UUID id) {
        return jpa.findById(id)
                .map(e -> Transaction.restore(e.getId(), e.getAccountId(), Money.of(e.getAmount().toPlainString()), e.getType(), e.getOccurredAt(), e.getDescription()));
    }

    @Override
    public boolean existsByAccountId(UUID accountId) {
        return jpa.existsByAccountId(accountId);
    }
}
