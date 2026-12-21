package AST.Expression.Statement.MemoryAccessStatement;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.ExecutionContext;

public class PrintExpression extends Expression {

    Expression expression;

    public PrintExpression(Expression returnExpression) {
        expression = returnExpression;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value res = evaluateExpression(expression,context);
        System.out.println(res);
        return res;
    }
}
