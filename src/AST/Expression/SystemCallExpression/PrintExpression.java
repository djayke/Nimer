package AST.Expression.SystemCallExpression;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.Value;

public class PrintExpression extends StatementExpression {

    private final Expression expression;

    public PrintExpression(Expression statementExpression) {
        this.expression = statementExpression;
    }

    @Override
    public Value evaluate() {
        Value value = evaluateExpression(expression);
        System.out.println(value);
        return value;
    }
}
