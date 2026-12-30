package Runtime.Operator.Template;

import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Value.Value;

import java.util.List;

public final class NumberTemplate implements TypeTemplate {

    // ===============================================================
    //  One Operand Operation
    // ===============================================================
    @Override
    public boolean supports(Operator operator, Value.Type operand) {
        return operand == Value.Type.NUMBER
                && operator == Operator.SUB;
    }

    @Override
    public Value evaluate(Operator operator, Value operand, ExecutionContext context) {
        double number = operand.asNumber();

        return switch (operator) {
            case SUB -> Value.number(-number);
            default -> throw unsupported(operator);
        };
    }

    // ===============================================================
    //  Two Operand Operation
    // ===============================================================
    @Override
    public boolean supports(Operator operator,Value.Type left,Value.Type right) {
        if (left != Value.Type.NUMBER || right != Value.Type.NUMBER) {
            return false;
        }

        return switch (operator) {
            case ADD, SUB, MUL, DIV, MOD, POW,
                 LESS_THAN, GREATER_THAN,
                 LESS_THAN_OR_EQUAL, GREATER_THAN_OR_EQUAL,
                 EQUAL, NOT_EQUAL -> true;
            default -> false;
        };
    }


    @Override
    public Value evaluate(Operator operator, Value left, Value right, ExecutionContext context) {
        double a = left.asNumber();
        double b = right.asNumber();

        return switch (operator) {
            case ADD -> Value.number(a + b);
            case SUB -> Value.number(a - b);
            case MUL -> Value.number(a * b);
            case DIV -> Value.number(a / b);
            case MOD -> Value.number(a % b);
            case POW -> Value.number(Math.pow(a, b));

            case LESS_THAN -> Value.bool(a < b);
            case GREATER_THAN -> Value.bool(a > b);
            case LESS_THAN_OR_EQUAL -> Value.bool(a <= b);
            case GREATER_THAN_OR_EQUAL -> Value.bool(a >= b);
            case EQUAL -> Value.bool(a == b);
            case NOT_EQUAL -> Value.bool(a != b);

            default -> throw unsupported(operator);
        };
    }

    private UnsupportedOperationException unsupported(Operator operator) {
        return new UnsupportedOperationException(
                "Unsupported numeric operation: " + operator
        );
    }
}