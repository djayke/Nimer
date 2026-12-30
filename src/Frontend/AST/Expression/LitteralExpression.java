package Frontend.AST.Expression;

import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public class LitteralExpression implements Expression {

    private final Value value;

    public LitteralExpression(Value value) {
        this.value = value;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        return value;
    }
}
