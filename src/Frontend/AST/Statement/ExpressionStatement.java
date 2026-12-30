package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;

public final class ExpressionStatement implements Statement {

    private final Expression expression;

    public ExpressionStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void execute(ExecutionContext context) {
        expression.evaluate(context);
    }

}