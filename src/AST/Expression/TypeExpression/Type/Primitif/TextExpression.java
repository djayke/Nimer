package AST.Expression.TypeExpression.Type.Primitif;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.OperationExpression;
import AST.Expression.Value;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;

public class TextExpression extends OperationExpression {

    public TextExpression(Expression left, Expression right, BinaryOperator operator)
    {
        super(left, right, operator);
    }

    @Override
    public Value evaluateOperation(Value left, Value right) {
        return switch (getBinaryOperator()) {
            case ADD -> Value.string(left.asString() + right.asString());
            default -> throw new IllegalArgumentException(
                    "Unsupported text operator: " + getBinaryOperator()
            );
        };
    }

    @Override
    public Value evaluateOperation(Value operand) {
        throw new IllegalArgumentException(
                "Unsupported text operator: " + getBinaryOperator()
        );
    }
}