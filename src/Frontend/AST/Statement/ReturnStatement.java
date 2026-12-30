package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Exception.ReturnSignal;

public class ReturnStatement implements Statement {

    private final Expression expression;

    public ReturnStatement(Expression returnExpression) {
        this.expression = returnExpression;
    }

    @Override
    public void execute(ExecutionContext context) {
        throw new ReturnSignal(expression.evaluate(context));
    }
}