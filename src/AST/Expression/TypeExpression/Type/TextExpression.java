package AST.Expression.TypeExpression.Type;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.OperationExpression;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.Value;

public class TextExpression extends OperationExpression {

    public TextExpression(Expression left, Expression right, BinaryOperator operator) {
        super(left, right, operator);
    }

    public TextExpression(Expression operand, UnaryOperator operator) {
        super(operand, operator);
    }

    @Override
    public Value evaluateOperation(Value operand) {
        throw new IllegalArgumentException(
                    "Unsupported unary operator: " + getUnaryOperator()
            );
    };


    @Override
    public Value evaluateOperation(Value left, Value right) {
        return switch (getBinaryOperator()) {
            case ADD -> new Value(left.asString() + right.asString());
            default -> throw new IllegalArgumentException(
                    "Unsupported binary operator: " + getBinaryOperator()
            );
        };
    }


}