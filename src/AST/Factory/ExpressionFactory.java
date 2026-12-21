package AST.Factory;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Type.ArithmeticExpression;
import AST.Expression.TypeExpression.Type.BooleanExpression;

public class ExpressionFactory {
    private ExpressionFactory() {}

    public static Expression arithmetic(
            Expression left,
            Expression right,
            BinaryOperator operator) {

        return new ArithmeticExpression(left, right, operator);
    }

    public static Expression booleanExpression(
            Expression left,
            Expression right,
            BinaryOperator operator) {

        return new BooleanExpression(left, right, operator);
    }
}
