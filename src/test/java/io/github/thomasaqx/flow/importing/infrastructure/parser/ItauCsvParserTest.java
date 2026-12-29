package io.github.thomasaqx.flow.importing.infrastructure.parser;

import io.github.thomasaqx.flow.importing.domain.InvalidStatementException;
import io.github.thomasaqx.flow.importing.domain.StatementLine;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ItauCsvParserTest {

    private final ItauCsvParser parser = new ItauCsvParser();

    @Test
    void parsesAnOutgoingLineKeepingTheSign() {
        StatementLine line = parser.parseLine("05/12/2026;PIX ENVIADO MARIA EXEMPLO;-1.200,00");

        assertThat(line).isEqualTo(new StatementLine(
                LocalDate.of(2026, 12, 5), "PIX ENVIADO MARIA EXEMPLO", new BigDecimal("-1200.00")));
    }

    @Test
    void parsesAmountsWithAndWithoutThousandsSeparator() {
        assertThat(parser.parseLine("20/12/2026;RENDIMENTOS;0,87").value()).isEqualByComparingTo("0.87");
        assertThat(parser.parseLine("20/12/2026;VENDA;1.234.567,89").value()).isEqualByComparingTo("1234567.89");
    }

    @Test
    void readsTheWholeStatementSkippingBalanceLines() throws IOException {
        List<StatementLine> lines = parseSample();

        assertThat(lines).hasSize(11);
        assertThat(lines).extracting(StatementLine::description).noneMatch(d -> d.startsWith("SALDO"));
        assertThat(lines.stream().map(StatementLine::value).reduce(BigDecimal.ZERO, BigDecimal::add))
                .isEqualByComparingTo("3133.52");
    }

    @Test
    void keepsRepeatedEntriesAndAccents() throws IOException {
        List<StatementLine> lines = parseSample();

        assertThat(lines).filteredOn(line -> line.description().equals("UBER TRIP")).hasSize(2);
        assertThat(lines).extracting(StatementLine::description).contains("FARMÁCIA SÃO JOÃO");
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "2026-12-05;NETFLIX.COM;-55,90",
            "05/12/2026;NETFLIX.COM;abc",
            "05/12/2026;NETFLIX.COM"
    })
    void reportsTheLineNumberOfAnInvalidLine(String invalidLine) {
        String content = "01/12/2026;SALDO ANTERIOR;1.523,40\n" + invalidLine;
        InputStream input = new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8));

        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(InvalidStatementException.class)
                .hasMessageContaining("line 2")
                .hasCauseInstanceOf(RuntimeException.class);
    }

    private List<StatementLine> parseSample() throws IOException {
        try (InputStream input = getClass().getResourceAsStream("/statements/itau-sample.csv")) {
            return parser.parse(input);
        }
    }
}
