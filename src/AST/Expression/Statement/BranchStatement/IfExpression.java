package AST.Expression.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Interface.ExecutionContext;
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
        super();
        this.conditions = conditions;
        this.blocks = blocks;
        this.elseBlock = elseBlock;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        for (int i = 0; i < conditions.size(); i++) {
            if (evaluateExpression(conditions.get(i),context).asBoolean()) {
                blocks.get(i).evaluate(context);
                return Value.VOID;
            }
        }

        if (elseBlock != null) {
            elseBlock.evaluate(context);
        }

        return Value.VOID;
    }

}