
package Runtime.Operator.Template;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.Arithmethic.AddExpression;
import Frontend.AST.Expression.OperatorExpression.Relational.EqualExpression;
import Frontend.AST.Expression.OperatorExpression.Relational.NotEqualExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Value.Value;

public final class StringTemplate implements TypeTemplate {

    @Override
    public boolean supports(Operator operator, Value.Type operand) {
        return false;
    }

    @Override
    public Expression evaluate(
            Operator operator,
            Expression operand,
            ExecutionContext context
    ) {
        throw unsupported(operator);
    }

    @Override
    public boolean supports(
            Operator operator,
            Value.Type left,
            Value.Type right
    ) {
        return switch (operator) {
            case ADD ->
                    (left == Value.Type.STRING || right == Value.Type.STRING)
                            && left != Value.Type.VOID
                            && right != Value.Type.VOID;

            case EQUAL, NOT_EQUAL ->
                    left == Value.Type.STRING
                            && right == Value.Type.STRING;

            default -> false;
        };
    }

    @Override
    public Expression evaluate(
            Operator operator,
            Expression left,
            Expression right,
            ExecutionContext context
    ) {
        return switch (operator) {
            case ADD -> new AddExpression(left, right);
            case EQUAL -> new EqualExpression(left, right);
            case NOT_EQUAL -> new NotEqualExpression(left, right);
            default -> throw unsupported(operator);
        };
    }

    private UnsupportedOperationException unsupported(Operator operator) {
        return new UnsupportedOperationException(
                "Unsupported string operation: " + operator
        );
    }
}
