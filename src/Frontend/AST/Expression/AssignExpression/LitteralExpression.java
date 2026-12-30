package Frontend.AST.Expression.AssignExpression;

import Frontend.AST.Expression.Expression;
import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public record LitteralExpression(Value value) implements Expression {

    @Override
    public Value evaluate(ExecutionContext context) {
        return value;
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return value.getType();
    }
}
