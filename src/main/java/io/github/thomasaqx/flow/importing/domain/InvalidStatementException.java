package io.github.thomasaqx.flow.importing.domain;

public class InvalidStatementException extends RuntimeException {

    public InvalidStatementException(int lineNumber, Throwable cause) {
        super("Invalid statement at line " + lineNumber, cause);
    }
}
