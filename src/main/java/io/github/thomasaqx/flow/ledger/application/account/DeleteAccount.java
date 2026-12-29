package io.github.thomasaqx.flow.ledger.application.account;

import io.github.thomasaqx.flow.ledger.domain.account.Account;
import io.github.thomasaqx.flow.ledger.domain.account.AccountHasTransactionsException;
import io.github.thomasaqx.flow.ledger.domain.account.AccountNotFoundException;
import io.github.thomasaqx.flow.ledger.domain.account.AccountRepository;
import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteAccount {
    private final AccountRepository repository;
    private final TransactionRepository transactions;


    public DeleteAccount(AccountRepository repository, TransactionRepository transactions) {
        this.repository = repository;
        this.transactions = transactions;
    }

    public void execute(UUID id){
        Account account = repository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
        if (transactions.existsByAccountId(id)) {
            throw new AccountHasTransactionsException(id);
        }
        repository.deleteById(account.getId());
    }
}
