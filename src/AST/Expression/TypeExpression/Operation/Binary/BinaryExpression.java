package AST.Expression.TypeExpression.Operation.Binary;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.Value;

public interface BinaryExpression {
    Expression getLeft();
    Expression getRight();
    BinaryOperator getBinaryOperator();
    Value evaluateOperation(Value left, Value right);
}
