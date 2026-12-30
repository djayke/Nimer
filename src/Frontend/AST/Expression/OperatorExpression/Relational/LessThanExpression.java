package Frontend.AST.Expression.OperatorExpression.Relational;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.OperationExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

public final class LessThanExpression extends OperationExpression {

    public LessThanExpression(Expression left, Expression right) {
        super(left,right, Operator.LESS_THAN);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value a = left.evaluate(context);
        Value b = right.evaluate(context);

        return Value.bool(a.asNumber() < b.asNumber());
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return Value.Type.BOOLEAN;
    }
}