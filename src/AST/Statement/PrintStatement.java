package AST.Statement;

import AST.Expression.Expression;
import AST.Node.SymbolTable.Value;
import AST.Node.SymbolTable.ExecutionContext;

public class PrintStatement implements Statement {

    Expression expression;

    public PrintStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void execute(ExecutionContext context) {
        Value res = expression.evaluate(context);
        System.out.println(res);
    }
}
