package Frontend.AST.Expression.OperatorExpression.Boolean;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.OperationExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

public final class NotExpression extends OperationExpression {

    public NotExpression(Expression left) {
        super(left,null, Operator.NOT);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value a = left.evaluate(context);

        if (a.getType() == Value.Type.BOOLEAN) {
            return Value.bool(!a.asBoolean());
        }

        return left.evaluate(context);
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return Value.Type.BOOLEAN;
    }
}