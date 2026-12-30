package Runtime.Operator.Template;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.Arithmethic.*;
import Frontend.AST.Expression.OperatorExpression.Relational.*;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Value.Value;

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
    public Expression evaluate(Operator operator, Expression operand, ExecutionContext context) {
        return switch (operator) {
            case SUB -> new MinusExpression(operand);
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
    public Expression evaluate(Operator operator, Expression left, Expression right, ExecutionContext context) {
        return switch (operator) {
            case ADD -> new AddExpression(left,right);
            case SUB -> new SubExpression(left,right);
            case MUL -> new MulExpression(left,right);
            case DIV -> new DivExpression(left,right);
            case MOD -> new ModExpression(left,right);
            case POW -> new PowExpression(left,right);

            case LESS_THAN -> new LessThanExpression(left,right);
            case GREATER_THAN -> new GreaterThanExpression(left,right);
            case LESS_THAN_OR_EQUAL -> new LessEqualThanExpression(left,right);
            case GREATER_THAN_OR_EQUAL -> new GreaterEqualThanExpression(left,right);
            case EQUAL -> new EqualExpression(left, right);
            case NOT_EQUAL -> new NotEqualExpression(left, right);

            default -> throw unsupported(operator);
        };
    }

    private UnsupportedOperationException unsupported(Operator operator) {
        return new UnsupportedOperationException(
                "Unsupported numeric operation: " + operator
        );
    }
}