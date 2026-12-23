package io.github.thomasaqx.flow.ledger.infrastructure.web.transaction;

import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CreateTransactionRequestDTO(BigDecimal amount, TransactionType type, LocalDate occurredAt, String description) {
}
