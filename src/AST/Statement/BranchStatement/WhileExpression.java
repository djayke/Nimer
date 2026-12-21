package AST.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Statement.StatementExpression;
import AST.Expression.Value;

public class WhileExpression extends ControlExpression {

    private final Expression condition;
    private final StatementExpression block;

    public WhileExpression(Expression condition, StatementExpression block) {
        this.condition = condition;
        this.block = block;
    }

    @Override
    public Value evaluate() {
        while (evaluateExpression(condition).asBoolean()) {
            block.evaluate();
        }

        return Value.VOID;
    }
}