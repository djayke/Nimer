package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionResult;
import Runtime.Exception.UndefinedVariableException;
import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public class AssignementStatement implements Statement {
    private final String id;
    private final Expression expression;
    private final int error;

    public AssignementStatement(String id, Expression expression, int error) {
        this.id = id;
        this.expression = expression;
        this.error = error;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        Value value = expression.evaluate(context);

        try {
            context.symbol().assignVariable(id, value);
        } catch (IllegalStateException e) {
            throw new UndefinedVariableException(id, error);
        }

        return ExecutionResult.NORMAL;
    }
}

