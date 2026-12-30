package Runtime.Exception;

import Runtime.Value.Value;

public final class ReturnSignal extends RuntimeException {

    private final Value value;

    public ReturnSignal(Value value) {
        super(null, null, false, false);
        this.value = value;
    }

    public Value getValue() {
        return value;
    }
}