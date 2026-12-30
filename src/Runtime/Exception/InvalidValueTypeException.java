package Runtime.Exception;

import Runtime.Value.Value;

public final class InvalidValueTypeException extends RuntimeException {

    private final Value.Type expected;
    private final Value.Type actual;

    public InvalidValueTypeException(
            Value.Type expected,
            Value.Type actual
    ) {
        super("Expected " + expected + ", got " + actual);
        this.expected = expected;
        this.actual = actual;
    }

    public Value.Type getExpected() {
        return expected;
    }

    public Value.Type getActual() {
        return actual;
    }
}