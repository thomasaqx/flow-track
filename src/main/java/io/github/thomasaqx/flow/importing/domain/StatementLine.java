package io.github.thomasaqx.flow.importing.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record StatementLine(LocalDate date, String description, BigDecimal value) {
}
