package AST.Statement;

import AST.Expression.Expression;
import AST.Node.SymbolTable.ExecutionContext;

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