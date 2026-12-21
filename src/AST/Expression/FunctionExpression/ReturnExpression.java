package AST.Expression.FunctionExpression;

import AST.Expression.Expression;
import AST.Expression.Value;

public class ReturnExpression extends Expression {

    private final Expression expression;

    public ReturnExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public Value evaluate() {
        return expression.evaluate();
    }
}