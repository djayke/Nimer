package AST.Expression.ControlFlowExpression;

import AST.Expression.Expression;
import AST.Expression.Value;

public class WhileExpression extends Expression {

    private final Expression condition;
    private final Expression block;

    public WhileExpression(Expression condition, Expression block) {
        this.condition = condition;
        this.block = block;
    }

    @Override
    public Value evaluate() {
        while (condition.evaluate().asBoolean()) {
            block.evaluate();
        }

        return Value.VOID;
    }
}