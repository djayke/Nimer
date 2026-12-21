package AST.Expression.ControlFlowExpression;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.Value;

public class WhileExpression extends StatementExpression {

    private final Expression condition;
    private final Expression block;

    public WhileExpression(Expression condition, Expression block) {
        this.condition = condition;
        this.block = block;
    }

    @Override
    public Value evaluate() {
        while (evaluateExpression(condition).asBoolean()) {
            evaluateExpression(block);
        }

        return Value.VOID;
    }
}