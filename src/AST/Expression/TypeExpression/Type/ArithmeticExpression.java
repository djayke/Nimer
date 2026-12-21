package AST.Expression.TypeExpression.Type;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.OperationExpression;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.Value;


public class ArithmeticExpression extends OperationExpression {

    public ArithmeticExpression(Expression left, Expression right, BinaryOperator operator) {
        super(left, right, operator);
    }

    public ArithmeticExpression(Expression operand, UnaryOperator operator) {
        super(operand, operator);
    }


    @Override
    public Value evaluateOperation(Value operand) {
        return switch (getUnaryOperator()) {
            case NEGATIVE -> new Value(-operand.asDouble());
            default -> throw new IllegalArgumentException(
                    "Unsupported unary operator: " + getUnaryOperator()
            );
        };
    }

    @Override
    public Value evaluateOperation(Value left, Value right) {
        return switch (getBinaryOperator()) {
            case ADD -> {
                if (requireNumber(left,right))
                    yield new Value(left.asDouble() + right.asDouble());
                else
                    yield new Value(left.asString() + right.asString());
            }
            case SUB -> new Value(left.asDouble() - right.asDouble());
            case MUL -> new Value(left.asDouble() * right.asDouble());
            case DIV -> new Value(left.asDouble() / right.asDouble());
            case MOD -> new Value(left.asDouble() % right.asDouble());
            case POW -> new Value(Math.pow(left.asDouble(), right.asDouble()));
            default -> throw new IllegalArgumentException(
                    "Unsupported binary operator: " + binaryOperator
            );
        };
    }

    private boolean requireNumber(Value left, Value right) {
        return left.isDouble() && right.isDouble();
    }

}
