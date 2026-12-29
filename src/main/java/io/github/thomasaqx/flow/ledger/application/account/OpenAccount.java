package io.github.thomasaqx.flow.ledger.application.account;

import io.github.thomasaqx.flow.ledger.domain.account.Account;
import io.github.thomasaqx.flow.ledger.domain.account.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class OpenAccount {

    private final AccountRepository repository;

    public OpenAccount(AccountRepository repository) {
        this.repository = repository;
    }

    public Account execute(String name){
        Account account = Account.open(name);
        repository.save(account);
        return account;
    }


}
