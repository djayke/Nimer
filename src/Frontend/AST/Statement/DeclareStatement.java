package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionResult;
import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public class DeclareStatement implements Statement {

    private final String id;
    private final Expression initializer;

    public DeclareStatement(String id, Expression initialize) {
        this.id = id;
        this.initializer = initialize;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        Value value = initializer != null
                ? initializer.evaluate(context)
                : Value.NULL;

        context.symbol().declareVariable(id, value);
        return ExecutionResult.NORMAL;
    }
}
