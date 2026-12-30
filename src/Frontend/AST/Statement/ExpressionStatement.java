package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;

public final class ExpressionStatement implements Statement {

    private final Expression expression;

    public ExpressionStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        expression.evaluate(context);
        return ExecutionResult.NORMAL;
    }

}