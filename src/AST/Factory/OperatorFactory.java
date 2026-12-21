
package AST.Factory;

import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import Antlr.TParser;

import static AST.Expression.TypeExpression.Operation.Unary.UnaryOperator.NEGATIVE;
import static AST.Expression.TypeExpression.Operation.Unary.UnaryOperator.NOT;

public final class OperatorFactory {

    private OperatorFactory() {}

    public static BinaryOperator binary(int tokenType) {
        return switch (tokenType) {
            case TParser.ADD -> BinaryOperator.ADD;
            case TParser.SUB -> BinaryOperator.SUB;
            case TParser.MUL -> BinaryOperator.MUL;
            case TParser.DIV -> BinaryOperator.DIV;
            case TParser.MOD -> BinaryOperator.MOD;
            case TParser.POW -> BinaryOperator.POW;

            case TParser.LT -> BinaryOperator.LESS_THAN;
            case TParser.LTEQ -> BinaryOperator.LESS_THAN_OR_EQUAL;
            case TParser.GT -> BinaryOperator.GREATER_THAN;
            case TParser.GTEQ -> BinaryOperator.GREATER_THAN_OR_EQUAL;
            case TParser.EQ -> BinaryOperator.EQUAL;
            case TParser.NEQ -> BinaryOperator.NOT_EQUAL;

            default -> throw new IllegalArgumentException(
                    "Unknown binary operator token: " + tokenType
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

}
