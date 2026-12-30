package Runtime.Exception;

public final class UndefinedVariableException extends RuntimeException {

    private final int line;

    public UndefinedVariableException(String name) {
        this(name, -1);
    }

    public UndefinedVariableException(String name, int line) {
        super(line < 0
                ? "Undefined variable: " + name
                : "Undefined variable '" + name
                + "' at line " + line);

        this.line = line;
    }

    public int getLine() {
        return line;
    }

}