package Frontend.AST.Expression;

import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public class VariableExpression implements Expression {

    private final String id;

    public VariableExpression(String ctx)
    {
        id = ctx;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        return context.symbol().getVariable(this.id);
    }

}
