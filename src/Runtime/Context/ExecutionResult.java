package Runtime.Context;

import Runtime.Value.Value;

public final class ExecutionResult {

    public enum Type {
        NORMAL,
        BREAK,
        CONTINUE,
        RETURN
    }

    private final Type type;
    private final Value value;

    private ExecutionResult(Type type, Value value) {
        this.type = type;
        this.value = value;
    }

    public static final ExecutionResult NORMAL =
            new ExecutionResult(Type.NORMAL, null);

    public static final ExecutionResult BREAK =
            new ExecutionResult(Type.BREAK, null);

    public static final ExecutionResult CONTINUE =
            new ExecutionResult(Type.CONTINUE, null);

    public static ExecutionResult returning(Value value) {
        return new ExecutionResult(Type.RETURN, value);
    }

    public Type getType() {
        return type;
    }

    public Value getValue() {
        return value;
    }
}