package io.github.thomasaqx.flow.ledger.domain.account;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Port: defines the domain behavior
public interface AccountRepository {

    void save(Account account);

    Optional<Account> findById(UUID id);

    List<Account> findAll();

    void deleteById(UUID id);

}
