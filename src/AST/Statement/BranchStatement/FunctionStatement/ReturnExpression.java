package AST.Statement.BranchStatement.FunctionStatement;

import AST.Expression.Expression;
import AST.Statement.StatementExpression;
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