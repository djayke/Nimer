package Runtime.Value;

import Runtime.Exception.InvalidValueTypeException;
import Runtime.Function.BoundMethod;

import java.util.Objects;


public final class Value {

    public enum Type {
        NUMBER, STRING, BOOLEAN, NULL, VOID, OBJECT, METHOD, REFERENCE
    }

    public static final Value VOID = new Value(Type.VOID, null);
    public static final Value NULL = new Value(Type.NULL, null);

    private final Type type;
    private final Object value;

    public Value(Type type, Object value) {
        this.type = Objects.requireNonNull(type);

        this.value = switch (type) {
            case NUMBER -> {
                if (!(value instanceof Number n)) {
                    throw new IllegalArgumentException("Invalid NUMBER value");
                }
                yield n.doubleValue();
            }
            case STRING -> {
                if (!(value instanceof String)) {
                    throw new IllegalArgumentException("Invalid STRING value");
                }
                yield value;
            }
            case BOOLEAN -> {
                if (!(value instanceof Boolean)) {
                    throw new IllegalArgumentException("Invalid BOOLEAN value");
                }
                yield value;
            }
            case OBJECT -> {
                if (!(value instanceof Obj)) {
                    throw new IllegalArgumentException("Invalid OBJECT value");
                }
                yield value;
            }
            case METHOD -> {
                if (!(value instanceof BoundMethod)) {
                    throw new IllegalArgumentException("Invalid METHOD value");
                }
                yield value;
            }
            case REFERENCE -> {
                if (!(value instanceof MemberReference)) {
                    throw new IllegalArgumentException("Invalid REFERENCE value");
                }
                yield value;
            }
            case NULL, VOID -> {
                if (value != null) {
                    throw new IllegalArgumentException(type + " cannot contain a value");
                }
                yield null;
            }

            };
        };


    public static Value bool(boolean value) {
        return new Value(Type.BOOLEAN, value);
    }

    public static Value number(double value) {
        return new Value(Type.NUMBER, value);
    }

    public static Value string(String value) {
        return new Value(Type.STRING, value);
    }

    public static Value object(Obj value) {
        return new Value(Type.OBJECT, value);
    }

    public static Value method(BoundMethod value) {
        return new Value(Type.METHOD, value);
    }

    public static Value reference(MemberReference value) {return new Value(Type.REFERENCE, value);}

    public String asString() {
        require(Type.STRING);
        return (String) value;
    }

    public double asNumber() {
        require(Type.NUMBER);
        return (double) value;
    }

    public boolean asBoolean() {
        require(Type.BOOLEAN);
        return (boolean) value;
    }

    public Obj asObject() {
        require(Type.OBJECT);
        return (Obj) value;
    }

    public BoundMethod asMethod() {
        require(Type.METHOD);
        return (BoundMethod) value;
    }

    private void require(Type expected) {
        if (type != expected) {
            throw new InvalidValueTypeException(expected, type);
        }
    }

    public MemberReference asReference() {
        require(Type.REFERENCE);
        return (MemberReference) value;
    }

    public Type getType() {
        return type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Value other)) return false;

        return type == other.type && Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, value);
    }

    @Override
    public String toString() {
        return switch (type) {
            case STRING -> asString();
            case NUMBER -> String.valueOf(asNumber());
            case BOOLEAN -> String.valueOf(asBoolean());
            case NULL -> "null";
            case VOID -> "void";
            case OBJECT -> asObject().toString();
            case METHOD -> "<method>";
            case REFERENCE -> "<reference>";
        };
    }
}