package AST.Node.SymbolTable;

public final class Value {

    public enum Type {
        NUMBER, STRING, BOOLEAN, NULL, VOID
    }

    public static final Value VOID = new Value(Type.VOID, null);
    public static final Value NULL = new Value(Type.NULL, null);

    private final Type type;
    private final Object value;

    public Value(Type type, Object value) {
        this.type = type;
        this.value = value;
    }

    public static Value bool(boolean value) { return new Value(Type.BOOLEAN, value); }

    public static Value number(double value) { return new Value(Type.NUMBER, value); }

    public static Value string(String value) {
        return new Value(Type.STRING, value);
    }

    public Value getValue() {
        return switch (getType()){
            case Type.BOOLEAN ->  Value.bool(asBoolean());
            case Type.NUMBER ->  Value.number(asNumber());
            case Type.STRING ->  Value.string(asString());
            default -> Value.NULL;
        };
    }

    public Type getType() { return type; }

    public String asString() {
        require(Type.STRING);
        return (String) value;
    }

    public double asNumber() {
        require(Type.NUMBER);
        return Double.parseDouble(value.toString());
    }

    public boolean asBoolean() {
        require(Type.BOOLEAN);
        return Boolean.parseBoolean(value.toString());
    }

    private void require(Type expected){
        if(type != expected){
            throw new IllegalStateException(
                    "Expected " + expected + ". got " + type
             );
        }
    }

    @Override
    public boolean equals(Object o) {

        if(value == o) {
            return true;
        }

        if(value == null || o == null || o.getClass() != this.getClass()) {
            return false;
        }

        Value that = (Value)o;

        return this.value.equals(that.value);
    }

    @Override
    public String toString() {
        return switch (type) {
            case STRING -> asString();
            case NUMBER -> String.valueOf(asNumber());
            case BOOLEAN -> String.valueOf(asBoolean());
            case NULL -> "null";
            case VOID -> "void";
        };

    }


}

