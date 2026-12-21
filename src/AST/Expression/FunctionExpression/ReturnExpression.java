package AST.Expression.FunctionExpression;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.Value;

public class ReturnExpression extends StatementExpression {

    private final Expression expression;

    public ReturnExpression(Expression statementExpression) {
        this.expression = statementExpression;
    }

    @Override
    public Value evaluate() {
        return evaluateExpression(expression);
    }
}