package io.github.thomasaqx.flow.importing.domain;

import java.io.InputStream;
import java.util.List;

public interface StatementParser {
    List<StatementLine> parse(InputStream input);
}
