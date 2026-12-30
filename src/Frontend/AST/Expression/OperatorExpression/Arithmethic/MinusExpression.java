package Frontend.AST.Expression.OperatorExpression.Arithmethic;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.OperationExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

public final class MinusExpression extends OperationExpression {

    public MinusExpression(Expression left) {
        super(left,null, Operator.SUB);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value a = left.evaluate(context);

        if (a.getType() == Value.Type.NUMBER) {
            return Value.number(0 - a.asNumber());
        }

        return left.evaluate(context);
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return Value.Type.NUMBER;
    }

}