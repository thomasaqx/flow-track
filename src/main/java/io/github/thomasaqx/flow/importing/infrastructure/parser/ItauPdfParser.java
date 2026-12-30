package io.github.thomasaqx.flow.importing.infrastructure.parser;

import io.github.thomasaqx.flow.importing.domain.StatementLine;
import io.github.thomasaqx.flow.importing.domain.StatementParser;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ItauPdfParser implements StatementParser {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Pattern LINE =
            Pattern.compile("(\\d{2}/\\d{2}/\\d{4}) (.+) (-?[\\d.]+,\\d{2})");

    @Override
    public List<StatementLine> parse(InputStream input) {
        try (PDDocument document = Loader.loadPDF(input.readAllBytes())) {
            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setSortByPosition(true);
            String text = stripper.getText(document);

            List<StatementLine> result = new ArrayList<>();
            for (String line : text.lines().toList()) {
                Optional<StatementLine> statementLine = parseLine(line);
                if (statementLine.isPresent() && !statementLine.get().description().startsWith("SALDO")) {
                    result.add(statementLine.get());
                }
            }
            return result;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    Optional<StatementLine> parseLine(String line) {
        Matcher matcher = LINE.matcher(line.strip());
        if (!matcher.matches()) {
            return Optional.empty();
        }
        LocalDate date = LocalDate.parse(matcher.group(1), DATE_FORMAT);
        String description = matcher.group(2);
        BigDecimal value = new BigDecimal(matcher.group(3).replace(".", "").replace(",", "."));
        return Optional.of(new StatementLine(date, description, value));
    }
}