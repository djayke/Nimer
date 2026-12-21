package AST.Expression.TypeExpression.Operation;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;

public class AdditionOperatorExpression extends OperationExpression {

    public AdditionOperatorExpression(Expression left, Expression right) {
        super(left, right, BinaryOperator.ADD);
    }

    @Override
    public Value evaluateOperation(Value left, Value right) {

        if (left.getType() == Value.Type.STRING || right.getType() == Value.Type.STRING) {
            return Value.string(left + right.toString());
        }

        if (left.getType() == Value.Type.NUMBER && right.getType() == Value.Type.NUMBER) {
            return Value.number(left.asNumber() + right.asNumber());
        }

        throw new IllegalArgumentException(
                "Cannot add " + left.getType() + " and " + right.getType()
        );

    }

    @Override
    public Value evaluateOperation(Value operand) {
        throw new IllegalArgumentException(
                "Unsupported types for addition: " + operand.getType()
        );
    }
}
