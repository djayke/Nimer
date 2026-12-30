package Frontend.AST.Expression.OperatorExpression.Boolean;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.OperationExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

public final class AndExpression extends OperationExpression {

    public AndExpression(Expression left, Expression right) {
        super(left,right, Operator.AND);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        boolean a = left.evaluate(context).asBoolean();

        if (!a) {
            return Value.bool(false);
        }

        return Value.bool(right.evaluate(context).asBoolean());
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return Value.Type.BOOLEAN;
    }
}