package io.github.thomasaqx.flow.ledger.application.account;

import io.github.thomasaqx.flow.ledger.domain.account.Account;
import io.github.thomasaqx.flow.ledger.domain.account.AccountNotFoundException;
import io.github.thomasaqx.flow.ledger.domain.account.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FindAccount {
    private final AccountRepository repository;

    public FindAccount(AccountRepository repository) {
        this.repository = repository;
    }

    public Account execute (UUID id){
       return repository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
    }

    public List<Account> executeList() {
        return repository.findAll();
    }

}
