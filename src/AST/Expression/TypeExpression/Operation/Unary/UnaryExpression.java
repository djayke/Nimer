package AST.Expression.TypeExpression.Operation.Unary;

import AST.Expression.Expression;
import AST.Expression.Value;

public interface UnaryExpression {
    Expression getOperand();
    UnaryOperator getUnaryOperator();
    Value evaluateOperation(Value operand);
}
