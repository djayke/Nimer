package Frontend.AST.Expression.AssignExpression;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;

public interface AssignableExpression extends Expression {
    Value assign(ExecutionContext context, Value value);
}