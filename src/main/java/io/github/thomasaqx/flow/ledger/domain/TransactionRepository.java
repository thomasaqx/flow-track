package io.github.thomasaqx.flow.ledger.domain;

import java.util.Optional;
import java.util.UUID;

// Defindo comportamento do domínio de transação
public interface TransactionRepository {

    void save (Transaction transaction);

    Optional<Transaction> findById(UUID id);
}
