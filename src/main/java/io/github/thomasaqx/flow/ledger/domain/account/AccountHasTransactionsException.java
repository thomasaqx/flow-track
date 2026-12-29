package io.github.thomasaqx.flow.ledger.domain.account;

import java.util.UUID;

public class AccountHasTransactionsException extends RuntimeException {
    public AccountHasTransactionsException(UUID id) {
        super("Account has transactions: " + id);
    }
}
