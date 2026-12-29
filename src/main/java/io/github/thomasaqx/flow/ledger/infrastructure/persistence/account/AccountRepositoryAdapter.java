package io.github.thomasaqx.flow.ledger.infrastructure.persistence.account;

import io.github.thomasaqx.flow.ledger.domain.account.Account;
import io.github.thomasaqx.flow.ledger.domain.account.AccountRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Implements the domain behavior
@Repository
public class AccountRepositoryAdapter implements AccountRepository {
    private final AccountJpaRepository jpa;

    public AccountRepositoryAdapter(AccountJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void save(Account account) {
        var accountEntity = new AccountJpaEntity(account.getId(), account.getName(), account.getCreatedAt());
        jpa.save(accountEntity);
    }

    @Override
    public Optional<Account> findById(UUID id) {
        return jpa.findById(id)
                .map(e -> Account.restore(e.getId(), e.getName(), e.getCreatedAt()));
    }

    @Override
    public List<Account> findAll() {
        return jpa.findAll()
                .stream().map(e -> Account.restore(e.getId(), e.getName(), e.getCreatedAt())).toList();
    }

    @Override
    public void deleteById(UUID id) {
        jpa.deleteById(id);
    }
}
