package AST.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Statement.StatementExpression;

import java.util.List;

public class BlockExpression extends StatementExpression {

    private final List<Expression> expressions;

    public BlockExpression(List<Expression> expressions) {
        this.expressions = expressions;
    }

    @Override
    public Value evaluate() {
        Value result = Value.VOID;

        for (Expression statementExpression : expressions) {
            if (statementExpression != null) {
                result = evaluateExpression(statementExpression);
            }
        }

        return result;
    }
}