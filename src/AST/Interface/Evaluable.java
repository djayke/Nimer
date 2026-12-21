package AST.Interface;

import AST.Expression.Expression;
import AST.Expression.Value;

public interface Evaluable {
    Value evaluate(ExecutionContext context);
    Value evaluateExpression(Expression expression, ExecutionContext context);
}