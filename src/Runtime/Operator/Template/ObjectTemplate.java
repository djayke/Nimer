package Runtime.Operator.Template;

import Frontend.AST.Expression.AccessExpression.MemberAccessExpression;
import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Frontend.AST.Expression.AccessExpression.MemberExpression;
import Runtime.Value.Value;

public final class ObjectTemplate implements TypeTemplate {

    @Override
    public boolean supports(Operator operator, Value.Type operand) {
        return false;
    }

    @Override
    public boolean supports(Operator operator, Value.Type left, Value.Type right) {
        return switch (operator) {
            case MEMBER_ACCESS, MEMBER_REFERENCE ->
                    left == Value.Type.OBJECT && right == Value.Type.STRING;

            default -> false;
        };
    }
    @Override
    public Expression evaluate(Operator operator, Expression operand, ExecutionContext context) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Expression evaluate(
            Operator operator,
            Expression left,
            Expression right,
            ExecutionContext context
    ) {
        return switch (operator) {
            case MEMBER_ACCESS ->
                    new MemberAccessExpression(left, right);

            case MEMBER_REFERENCE ->
                    new MemberExpression(left, right);

            default ->
                    throw new UnsupportedOperationException(
                            "Unsupported object operator: " + operator
                    );
        };
    }

}