
package Frontend.AST.Expression.AssignExpression;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;

public record AssignmentExpression(AssignableExpression target, Expression expression) implements Expression {

    @Override
    public Value evaluate(ExecutionContext context) {
        return target.assign(context, expression.evaluate(context));
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return expression.getType(context);
    }
}
