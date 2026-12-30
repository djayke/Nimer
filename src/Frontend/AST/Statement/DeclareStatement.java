package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.LitteralExpression;
import Runtime.Context.ExecutionResult;
import Runtime.Value.Obj;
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

    /**
     * Initialize property in class
     * @param context
     * @param instance
     */
    public void initializeProperty(ExecutionContext context, Obj instance) {
        if (initializer == null || initializer instanceof LitteralExpression) {
            Value value = initializer != null
                    ? initializer.evaluate(context)
                    : Value.NULL;

            instance.set(id, value);
        } else {
            instance.setComputed(id, initializer);
        }
    }

    public String getName() {
        return id;
    }
}
