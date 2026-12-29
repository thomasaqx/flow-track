package io.github.thomasaqx.flow.ledger.infrastructure.persistence.transaction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransactionJpaRepository extends JpaRepository<TransactionJpaEntity, UUID>{

    boolean existsByAccountId(UUID accountId);

}
