package Runtime.Exception;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

public final class InvalidOperationException extends RuntimeException {

    private final Operator operator;
    private final Value.Type leftType;
    private final Value.Type rightType;
    private final int line;

    public InvalidOperationException(
            Operator operator,
            Value.Type operandType,
            int line
    ) {
        super("Unsupported unary operation: " + operator
                + " for " + operandType
                + " at line " + line);

        this.operator = operator;
        this.leftType = operandType;
        this.rightType = null;
        this.line = line;
    }

    public InvalidOperationException(
            Operator operator,
            Value.Type leftType,
            Value.Type rightType,
            int line
    ) {
        super("Unsupported binary operation: " + operator
                + " for " + leftType + ", " + rightType
                + " at line " + line);

        this.operator = operator;
        this.leftType = leftType;
        this.rightType = rightType;
        this.line = line;
    }

    public Operator getOperator() {
        return operator;
    }

    public int getLine() {
        return line;
    }

    public Value.Type getLeftType() {
        return leftType;
    }

    public Value.Type getRightType() {
        return rightType;
    }
}