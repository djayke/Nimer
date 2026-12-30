package Frontend.AST.Statement.Declaration;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.AssignExpression.LitteralExpression;
import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionResult;
import Runtime.Classes.Obj;
import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public record VariableDeclaration(String id, Expression initializer) implements Statement {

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
     *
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

}
