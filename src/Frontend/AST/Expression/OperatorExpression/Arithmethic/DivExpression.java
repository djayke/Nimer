package Frontend.AST.Expression.OperatorExpression.Arithmethic;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.OperationExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

public final class DivExpression extends OperationExpression {

    public DivExpression(Expression left, Expression right) {
        super(left,right, Operator.DIV);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value a = left.evaluate(context);
        Value b = right.evaluate(context);

        return Value.number(a.asNumber() / b.asNumber());
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return Value.Type.NUMBER;
    }
}