package AST.Expression.Type;

import AST.Expression.Operator.Operator;
import AST.Expression.Type.Template.TypeTemplate;
import AST.Node.SymbolTable.Value;

import static AST.Node.SymbolTable.Value.Type.VOID;

public final class StringTemplate implements TypeTemplate {

    // ===============================================================
    //  One Operand Operation
    // ===============================================================
    @Override
    public boolean supports(Operator operator, Value.Type operand) {
        return false;
    }

    @Override
    public Value evaluate(Operator operator, Value operand) {
        throw unsupported(operator);
    }

    // ===============================================================
    //  Two Operand Operation
    // ===============================================================
    @Override
    public boolean supports(Operator operator, Value.Type left, Value.Type right) {
        return switch (operator) {
            case ADD ->
                    (left == Value.Type.STRING || right == Value.Type.STRING)
                            && left != VOID
                            && right != VOID;

            case EQUAL, NOT_EQUAL ->
                    left == Value.Type.STRING
                            && right == Value.Type.STRING;

            case VOID ->
                    throw new IllegalArgumentException("Cannot concatenate a VOID value");

            default -> false;
        };
    }

    @Override
    public Value evaluate(Operator operator, Value left, Value right) {
        return switch (operator) {
            case ADD -> Value.string(
                    format(left) + format(right)
            );

            case EQUAL -> Value.bool(
                    format(left).equals(format(right))
            );

            case NOT_EQUAL -> Value.bool(
                    !format(left).equals(format(right))
            );

            default -> throw unsupported(operator);
        };
    }

    /**
     * Function retourne une value sur son type
     * @param value
     * @return
     */
    private String format(Value value) {
        return switch (value.getType()) {
            case STRING -> value.asString();
            case NUMBER -> String.valueOf(value.asNumber());
            case BOOLEAN -> String.valueOf(value.asBoolean());
            case NULL -> "null";
            case VOID -> "void";
        };
    }

    private UnsupportedOperationException unsupported(Operator operator) {
        return new UnsupportedOperationException(
                "Unsupported string operation: " + operator
        );
    }
}