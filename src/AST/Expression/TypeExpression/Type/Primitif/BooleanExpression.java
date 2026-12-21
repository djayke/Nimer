package AST.Expression.TypeExpression.Type.Primitif;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.TypeExpression.Operation.OperationExpression;
import AST.Expression.Value;
import AST.Interface.ExecutionContext;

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
            case AND -> Value.bool(left.asBoolean() && right.asBoolean());
            case OR -> Value.bool(left.asBoolean() || right.asBoolean());
            case LESS_THAN -> Value.bool(left.asNumber() < right.asNumber());
            case LESS_THAN_OR_EQUAL -> Value.bool(left.asNumber() <= right.asNumber());
            case GREATER_THAN -> Value.bool(left.asNumber() > right.asNumber());
            case GREATER_THAN_OR_EQUAL -> Value.bool(left.asNumber() >= right.asNumber());
            case EQUAL -> Value.bool(left.equals(right));
            case NOT_EQUAL -> Value.bool(!left.equals(right));
            default -> throw new IllegalArgumentException(
                    "Unsupported boolean operator: " + getBinaryOperator()
            );
        };
    }

    @Override
    public Value evaluateOperation(Value operand) {
        return switch (getUnaryOperator()) {
            case NOT -> Value.bool(!operand.asBoolean());

            default -> throw new IllegalArgumentException(
                    "Unsupported unary operator: " + getUnaryOperator()
            );
        };
    }

    @Override
    protected Value evaluateBinary(ExecutionContext context) {
        Value leftValue = evaluateExpression(getLeft(), context);

        if (getBinaryOperator() == BinaryOperator.AND && !leftValue.asBoolean())
            return Value.bool(false);

        if (getBinaryOperator() == BinaryOperator.OR && leftValue.asBoolean())
            return Value.bool(true);

        Value rightValue = evaluateExpression(getRight(), context);

        return evaluateOperation(
                leftValue,
                rightValue
        );
    }

}
