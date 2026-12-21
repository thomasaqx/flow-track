package io.github.thomasaqx.flow.ledger.domain;

import java.util.Optional;
import java.util.UUID;

// Port: defines the domain behavior
public interface AccountRepository {

    void save(Account account);

    Optional<Account> findById(UUID id);

}
