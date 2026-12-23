package io.github.thomasaqx.flow.ledger.infrastructure.web.account;

import java.time.Instant;
import java.util.UUID;

public record AccountResponseDTO(UUID id, String name, Instant createdAt) {
}
