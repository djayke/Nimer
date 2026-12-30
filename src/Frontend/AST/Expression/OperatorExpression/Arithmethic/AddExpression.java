package Frontend.AST.Expression.OperatorExpression.Arithmethic;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperatorExpression.OperationExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

public final class AddExpression extends OperationExpression {

    public AddExpression(Expression left, Expression right) {
        super(left,right, Operator.ADD);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value l = left.evaluate(context);
        Value r = right.evaluate(context);

        if (l.getType() == Value.Type.STRING
                || r.getType() == Value.Type.STRING) {
            return Value.string(l.toString() + r.toString());
        }

        return Value.number(l.asNumber() + r.asNumber());
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        Value.Type leftType = left.getType(context);
        Value.Type rightType = right.getType(context);

        if (leftType == Value.Type.STRING
                || rightType == Value.Type.STRING) {
            return Value.Type.STRING;
        }

        return Value.Type.NUMBER;
    }}