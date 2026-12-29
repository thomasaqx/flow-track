package io.github.thomasaqx.flow.importing.infrastructure.parser;

import io.github.thomasaqx.flow.importing.domain.InvalidStatementException;
import io.github.thomasaqx.flow.importing.domain.StatementLine;
import io.github.thomasaqx.flow.importing.domain.StatementParser;
import org.aspectj.apache.bcel.classfile.LineNumber;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ItauCsvParser implements StatementParser {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public List<StatementLine> parse(InputStream input) {
        var reader = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8));
        List<StatementLine> result = new ArrayList<>();

        int lineNumber = 0;
        for (String line : reader.lines().toList()) {
            lineNumber++;
            try {
                StatementLine statementLine = parseLine(line);
                if (!statementLine.description().startsWith("SALDO")) {
                    result.add(statementLine);
                }
            } catch (DateTimeParseException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
                throw new InvalidStatementException(lineNumber, e);
            }
        }
        return result;
    }

    StatementLine parseLine(String line) {
        String[] columns = line.split(";");
        LocalDate date = LocalDate.parse(columns[0], DATE_FORMAT);
        String description = columns[1];
        BigDecimal value = new BigDecimal(columns[2].replace(".", "").replace(",", "."));
        return new StatementLine(date, description, value);
    }

}
