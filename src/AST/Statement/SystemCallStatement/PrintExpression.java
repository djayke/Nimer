package AST.Statement.SystemCallStatement;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Statement.StatementExpression;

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
