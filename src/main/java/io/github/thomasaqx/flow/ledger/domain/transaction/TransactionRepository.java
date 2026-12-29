package io.github.thomasaqx.flow.ledger.domain.transaction;

import java.util.Optional;
import java.util.UUID;

// Port: defines the transaction domain behavior
public interface TransactionRepository {

    void save (Transaction transaction);

    Optional<Transaction> findById(UUID id);

    boolean existsByAccountId(UUID accountId);
}
