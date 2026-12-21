
package AST.Factory;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.TypeExpression.Type.Primitif.ArithmeticExpression;
import AST.Expression.TypeExpression.Type.Primitif.BooleanExpression;
import AST.Expression.TypeExpression.Operation.AdditionOperatorExpression;
import Antlr.TParser;

import static AST.Expression.TypeExpression.Operation.Unary.UnaryOperator.NEGATIVE;
import static AST.Expression.TypeExpression.Operation.Unary.UnaryOperator.NOT;

public final class OperatorFactory {

    private OperatorFactory() {}

    public static BinaryOperator binary(int tokenType) {
        return switch (tokenType) {
            // Calcul Operande
            case TParser.ADD -> BinaryOperator.ADD;
            case TParser.SUB -> BinaryOperator.SUB;
            case TParser.MUL -> BinaryOperator.MUL;
            case TParser.DIV -> BinaryOperator.DIV;
            case TParser.MOD -> BinaryOperator.MOD;
            case TParser.POW -> BinaryOperator.POW;

            // Relation Operande
            case TParser.LTEQ -> BinaryOperator.LESS_THAN_OR_EQUAL;
            case TParser.GTEQ -> BinaryOperator.GREATER_THAN_OR_EQUAL;
            case TParser.LT   -> BinaryOperator.LESS_THAN;
            case TParser.GT   -> BinaryOperator.GREATER_THAN;
            case TParser.EQ   -> BinaryOperator.EQUAL;
            case TParser.NEQ  -> BinaryOperator.NOT_EQUAL;

            default -> throw new IllegalArgumentException(
                    "Unknown binary operator: " + tokenType
            );
        };
    }

    public static UnaryOperator unary(int tokenType) {
        return switch (tokenType) {
            case TParser.SUB -> NEGATIVE;
            case TParser.NOT -> NOT;

            default -> throw new IllegalArgumentException(
                    "Unknown unary operator token: " + tokenType
            );
        };
    }

    public static Expression createBinary(
            Expression left,
            Expression right,
            BinaryOperator operator) {

        return switch (operator) {
            case ADD -> new AdditionOperatorExpression(left, right);
            case SUB, MUL, DIV, MOD, POW -> new ArithmeticExpression(left, right, operator);
            default -> new BooleanExpression(left, right, operator);
        };
    }

}
