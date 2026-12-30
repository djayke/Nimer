package Frontend.AST.Statement.Branchment;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Value.Value;

public class ReturnStatement implements Statement {

    private final Expression expression;

    public ReturnStatement(Expression returnExpression) {
        this.expression = returnExpression;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        Value value = expression == null
                ? Value.VOID
                : expression.evaluate(context);

        return ExecutionResult.returning(value);
    }
}