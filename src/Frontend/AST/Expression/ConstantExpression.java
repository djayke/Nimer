package Frontend.AST.Expression;

import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public class ConstantExpression implements Expression {

    private final Value value;

    public ConstantExpression(Value value) {
        this.value = value;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        return value;
    }
}
