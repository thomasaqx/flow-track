package io.github.thomasaqx.flow.ledger.domain;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class MoneyTest {

    @Test
    void addsTwoAmounts() {
        // Arrange (prepare): the two input values
        Money ten = Money.of("10.00");
        Money five = Money.of("5.00");

        // Act (execute): the operation being tested
        Money result = ten.plus(five);

        // Assert (verify): the expected result
        assertThat(result).isEqualTo(Money.of("15.00"));
    }

    @Test
    void equalAmountsCollapsInHashSet() {
        //Arrange
        Money ten0 = Money.of("10.00");
        Money ten1 = Money.of("10.00");
        Set<Money> moneySet = new HashSet<>();

        // Act
        moneySet.add(ten0);
        moneySet.add(ten1);

        // Assert
       assertThat(moneySet.size()).isEqualTo(1);

    }

    @Test
    void sameValueWithDifferentScaleIsEqual() {
        // Arrange
        Money oneDecimal = Money.of("10.0");
        Money twoDecimals = Money.of("10.00");

        // Assert
        assertThat(oneDecimal).isEqualTo(twoDecimals);
    }

    @Test
    void subtractsTwoAmounts() {
        // Arrange
        Money ten = Money.of("10.00");
        Money threeFifity = Money.of("3.50");

        // Act
        Money result = ten.minus(threeFifity);

        //Assert
        assertThat(result).isEqualTo(Money.of("6.50"));

    }

    @Test
    void knowsWhenItIsPositive() {
        assertThat(Money.of("10.00").isPositive()).isTrue();
        assertThat(Money.of("0.00").isPositive()).isFalse();
        assertThat(Money.of("-10.00").isPositive()).isFalse();

    }
}