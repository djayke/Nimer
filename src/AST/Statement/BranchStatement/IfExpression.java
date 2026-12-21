package AST.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Statement.StatementExpression;
import AST.Expression.Value;

import java.util.List;

public class IfExpression extends ControlExpression {

    private final List<Expression> conditions;
    private final List<StatementExpression> blocks;
    private final StatementExpression elseBlock;

    public IfExpression(
            List<Expression> conditions,
            List<StatementExpression> blocks,
            StatementExpression elseBlock) {
        this.conditions = conditions;
        this.blocks = blocks;
        this.elseBlock = elseBlock;
    }

    @Override
    public Value evaluate() {
        for (int i = 0; i < conditions.size(); i++) {
            if (evaluateExpression(conditions.get(i)).asBoolean()) {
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