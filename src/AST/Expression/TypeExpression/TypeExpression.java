package AST.Expression.TypeExpression;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.OperationExpression;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;

public abstract class TypeExpression extends OperationExpression {

    protected TypeExpression(Expression left, Expression right, BinaryOperator operator) {
        super(left, right, operator);
    }

    protected TypeExpression(Expression operand, UnaryOperator operator) {
        super(operand, operator);
    }
}
