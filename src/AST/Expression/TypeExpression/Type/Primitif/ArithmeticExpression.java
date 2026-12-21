package AST.Expression.TypeExpression.Type.Primitif;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.TypeExpression.Operation.OperationExpression;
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
            case NEGATIVE -> Value.number(-operand.asNumber());
            default -> throw new IllegalArgumentException(
                    "Unsupported unary operator: " + getUnaryOperator()
            );
        };
    }

    @Override
    public Value evaluateOperation(Value left, Value right) {
        return switch (getBinaryOperator()) {
            case ADD -> Value.number(left.asNumber() + right.asNumber());
            case SUB -> Value.number(left.asNumber() - right.asNumber());
            case MUL -> Value.number(left.asNumber() * right.asNumber());
            case DIV -> Value.number(left.asNumber() / right.asNumber());
            case MOD -> Value.number(left.asNumber() % right.asNumber());
            case POW -> Value.number(Math.pow(left.asNumber(), right.asNumber()));
            default -> throw new IllegalArgumentException(
                    "Unsupported binary operator: " + binaryOperator
            );
        };
    }

}
