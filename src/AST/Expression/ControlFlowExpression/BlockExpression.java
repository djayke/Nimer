package AST.Expression.ControlFlowExpression;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.Value;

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