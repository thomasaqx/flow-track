package io.github.thomasaqx.flow.ledger.infrastructure.web.transaction;


import io.github.thomasaqx.flow.ledger.application.transaction.CreateTransaction;
import io.github.thomasaqx.flow.ledger.domain.Money;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/accounts/{accountId}/transactions")
public class TransactionController {
    private final CreateTransaction createTransaction;

    public TransactionController(CreateTransaction createTransaction) {
        this.createTransaction = createTransaction;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponseDTO createTransaction(@PathVariable UUID accountId, @RequestBody CreateTransactionRequestDTO requestDTO){
        var transaction = createTransaction.execute(accountId, new Money(requestDTO.amount()), requestDTO.type(), requestDTO.occurredAt(), requestDTO.description());
        return new TransactionResponseDTO(transaction.getId(), transaction.getAccountId(), transaction.getAmount().amount(), transaction.getType(), transaction.getOccurredAt(), transaction.getDescription());
    }
}
