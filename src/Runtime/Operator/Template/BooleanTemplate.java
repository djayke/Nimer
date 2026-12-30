
package Runtime.Operator.Template;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.Boolean.AndExpression;
import Frontend.AST.Expression.OperatorExpression.Boolean.NotExpression;
import Frontend.AST.Expression.OperatorExpression.Boolean.OrExpression;
import Frontend.AST.Expression.OperatorExpression.Relational.EqualExpression;
import Frontend.AST.Expression.OperatorExpression.Relational.NotEqualExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Value.Value;

public final class BooleanTemplate implements TypeTemplate {

    @Override
    public boolean supports(Operator operator, Value.Type operand) {
        return operand == Value.Type.BOOLEAN
                && operator == Operator.NOT;
    }

    @Override
    public Expression evaluate(
            Operator operator,
            Expression operand,
            ExecutionContext context
    ) {
        return switch (operator) {
            case NOT -> new NotExpression(operand);
            default -> throw unsupported(operator);
        };
    }

    @Override
    public boolean supports(
            Operator operator,
            Value.Type left,
            Value.Type right
    ) {
        if (left != Value.Type.BOOLEAN || right != Value.Type.BOOLEAN) {
            return false;
        }

        return switch (operator) {
            case AND, OR, EQUAL, NOT_EQUAL -> true;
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
            case AND -> new AndExpression(left, right);
            case OR -> new OrExpression(left, right);
            case EQUAL -> new EqualExpression(left, right);
            case NOT_EQUAL -> new NotEqualExpression(left, right);
            default -> throw unsupported(operator);
        };
    }

    private UnsupportedOperationException unsupported(Operator operator) {
        return new UnsupportedOperationException(
                "Unsupported boolean operation: " + operator
        );
    }
}
