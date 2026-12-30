package Frontend.AST.Expression.OperatorExpression.Arithmethic;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.OperationExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

public final class PowExpression extends OperationExpression {

    public PowExpression(Expression left, Expression right) {
        super(left,right, Operator.POW);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value a = left.evaluate(context);
        Value b = right.evaluate(context);

        return Value.number(Math.pow(a.asNumber() , b.asNumber()));
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return Value.Type.NUMBER;
    }
}