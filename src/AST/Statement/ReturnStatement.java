package AST.Statement;

import AST.Expression.Expression;
import AST.Node.SymbolTable.ExecutionContext;
import AST.Node.SymbolTable.ReturnSignal;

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