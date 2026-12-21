package AST.Expression.TypeExpression.Type;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.OperationExpression;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.Value;

public class BooleanExpression extends OperationExpression {
    public BooleanExpression(Expression left, Expression right, BinaryOperator operator) {
        super(left, right, operator);
    }

    public BooleanExpression(Expression operand, UnaryOperator operator) {
        super(operand, operator);
    }

    @Override
    public Value evaluateOperation(Value left, Value right) {
        return switch (getBinaryOperator()) {
            case AND -> new Value(left.asBoolean() && right.asBoolean());
            case OR -> new Value(left.asBoolean() || right.asBoolean());
            case LESS_THAN -> new Value(left.asDouble() < right.asDouble());
            case LESS_THAN_OR_EQUAL -> new Value(left.asDouble() <= right.asDouble());
            case GREATER_THAN -> new Value(left.asDouble() > right.asDouble());
            case GREATER_THAN_OR_EQUAL -> new Value(left.asDouble() >= right.asDouble());
            case EQUAL -> new Value(left.equals(right));
            case NOT_EQUAL -> new Value(!left.equals(right));
            default -> throw new IllegalArgumentException(
                    "Unsupported boolean operator: " + getBinaryOperator()
            );
        };
    }

    @Override
    public Value evaluateOperation(Value operand) {
        return switch (getUnaryOperator()) {
            case NOT -> new Value(!operand.asBoolean());

            default -> throw new IllegalArgumentException(
                    "Unsupported unary operator: " + getUnaryOperator()
            );
        };
    }

    @Override
    protected Value evaluateBinary() {
        Value leftValue = evaluateExpression(getLeft());

        if (getBinaryOperator() == BinaryOperator.AND && !leftValue.asBoolean())
            return new Value(false);

        if (getBinaryOperator() == BinaryOperator.OR && leftValue.asBoolean())
            return new Value(true);

        Value rightValue = evaluateExpression(getRight());

        return evaluateOperation(
                leftValue,
                rightValue
        );
    }

}
