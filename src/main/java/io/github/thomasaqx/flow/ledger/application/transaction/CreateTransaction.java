package io.github.thomasaqx.flow.ledger.application.transaction;

import io.github.thomasaqx.flow.ledger.application.account.FindAccount;
import io.github.thomasaqx.flow.ledger.domain.Money;
import io.github.thomasaqx.flow.ledger.domain.transaction.Transaction;
import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionRepository;
import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionType;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class CreateTransaction {

    private final TransactionRepository repository;
    private final FindAccount findAccount;

    public CreateTransaction(TransactionRepository repository, FindAccount findAccount) {
        this.repository = repository;
        this.findAccount = findAccount;
    }

    public Transaction execute(UUID accountId, Money amount, TransactionType type, LocalDate occurredAt, String description) {
        findAccount.execute(accountId);
        Transaction transaction = Transaction.create(accountId, amount, type, occurredAt, description);
        repository.save(transaction);
        return transaction;
    }
}
