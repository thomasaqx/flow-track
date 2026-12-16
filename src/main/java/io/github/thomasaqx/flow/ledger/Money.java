package io.github.thomasaqx.flow.ledger;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount) {

    // of is the gateway
    public static Money of(String value) {
        return new Money(new BigDecimal(value));
    }

    // Value Object It is immutable: plus returns a new Money
    public Money plus(Money other) {
        return new Money(this.amount.add(other.amount));
    }

    public Money {
        amount = amount.setScale(2, RoundingMode.HALF_EVEN);
    }

    public Money minus (Money other) {
        return new Money(this.amount.subtract(other.amount));
    }
}
