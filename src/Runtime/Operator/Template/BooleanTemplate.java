package Runtime.Operator.Template;

import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Value.Value;

import java.util.List;

public final class BooleanTemplate implements TypeTemplate {

    // ===============================================================
    //  One Operand Operation
    // ===============================================================
    @Override
    public boolean supports(Operator operator, Value.Type operand) {
        return operand == Value.Type.BOOLEAN
                && operator == Operator.NOT;
    }

    @Override
    public Value evaluate(Operator operator, Value operand, ExecutionContext context) {
        boolean value = operand.asBoolean();

        return switch (operator) {
            case NOT -> Value.bool(!value);
            default -> throw unsupported(operator);
        };
    }


    // ===============================================================
    //  Two Operand Operation
    // ===============================================================
    @Override
    public boolean supports(Operator operator, Value.Type left, Value.Type right) {
        if (left != Value.Type.BOOLEAN || right != Value.Type.BOOLEAN) {
            return false;
        }

        return switch (operator) {
            case AND, OR, EQUAL, NOT_EQUAL -> true;
            default -> false;
        };
    }

    @Override
    public Value evaluate(Operator operator, Value left, Value right, ExecutionContext context) {
        boolean a =  left.asBoolean();
        boolean b =  right.asBoolean();

        return switch (operator) {
            case AND -> Value.bool(a && b);
            case OR -> Value.bool(a || b);
            case EQUAL -> Value.bool(a == b);
            case NOT_EQUAL -> Value.bool(a != b);

            default -> throw unsupported(operator);
        };
    }

    private UnsupportedOperationException unsupported(Operator operator) {
        return new UnsupportedOperationException(
                "Unsupported boolean operation: " + operator
        );
    }
}