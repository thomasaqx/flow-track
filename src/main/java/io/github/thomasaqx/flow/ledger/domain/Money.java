package io.github.thomasaqx.flow.ledger.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount) {

    public Money {
        if (amount == null) {
            throw new IllegalArgumentException("Amount is required");
        }
        amount = amount.setScale(2, RoundingMode.HALF_EVEN);
    }

    // of is the gateway
    public static Money of(String value) {
        return new Money(new BigDecimal(value));
    }

    // Value Object: it is immutable, so plus returns a new Money
    public Money plus(Money other) {
        return new Money(this.amount.add(other.amount));
    }


    public Money minus(Money other) {
        return new Money(this.amount.subtract(other.amount));
    }

    public boolean isPositive() {
        return this.amount.compareTo(BigDecimal.ZERO) > 0;
    }
}
