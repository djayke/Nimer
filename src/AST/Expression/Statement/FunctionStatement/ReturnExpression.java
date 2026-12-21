package AST.Expression.Statement.FunctionStatement;

import AST.Expression.Expression;
import AST.Interface.ExecutionContext;
import AST.Expression.Value;

public class ReturnExpression extends Expression {

    private final Expression expression;

    public ReturnExpression(Expression returnExpression) {
        this.expression = returnExpression;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        return evaluateExpression(expression, context);
    }

}