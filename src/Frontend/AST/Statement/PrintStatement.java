package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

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
