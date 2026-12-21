package AST.Expression.ControlFlowExpression;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.Value;

import java.util.List;

public class IfExpression extends StatementExpression {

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
            if (evaluateExpression(conditions.get(i)).asBoolean()) {
                evaluateExpression(blocks.get(i));
                return Value.VOID;
            }
        }

        if (elseBlock != null) {
            evaluateExpression(elseBlock);
        }

        return Value.VOID;
    }
}