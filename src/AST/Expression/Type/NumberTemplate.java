package AST.Expression.Type;

import AST.Expression.Operator.Operator;
import AST.Expression.Type.Template.TypeTemplate;
import AST.Node.SymbolTable.Value;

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

    // ===============================================================
    //  Two Operand Operation
    // ===============================================================
    @Override
    public Value evaluate(Operator operator, Value operand) {
        double number = operand.getValue().asNumber();

        return switch (operator) {
            case SUB -> Value.number(-number);
            default -> throw unsupported(operator);
        };
    }

    @Override
    public Value evaluate(Operator operator, Value left, Value right) {
        double a = left.getValue().asNumber();
        double b = right.getValue().asNumber();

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