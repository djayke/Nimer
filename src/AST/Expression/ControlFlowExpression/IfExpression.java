package AST.Expression.ControlFlowExpression;

import AST.Expression.Expression;
import AST.Expression.Value;

import java.util.List;

public class IfExpression extends Expression {

    private final List<Expression> conditions;
    private final List<Expression> blocks;
    private final Expression elseBlock;

    public IfExpression(
            List<Expression> conditions,
            List<Expression> blocks,
            Expression elseBlock) {
        this.conditions = conditions;
        this.blocks = blocks;
        this.elseBlock = elseBlock;
    }

    @Override
    public Value evaluate() {
        for (int i = 0; i < conditions.size(); i++) {
            if (conditions.get(i).evaluate().asBoolean()) {
                blocks.get(i).evaluate();
                return Value.VOID;
            }
        }

        if (elseBlock != null) {
            elseBlock.evaluate();
        }

        return Value.VOID;
    }
}