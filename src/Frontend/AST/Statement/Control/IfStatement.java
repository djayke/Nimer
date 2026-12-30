package Frontend.AST.Statement.Control;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Statement.BlockStatement;
import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Value.Value;

import java.util.List;

public final class IfStatement implements Statement {

    private final List<Expression> conditions;
    private final List<BlockStatement> blocks;
    private final BlockStatement elseBlock;

    public IfStatement(
            List<Expression> conditions,
            List<BlockStatement> blocks,
            BlockStatement elseBlock) {

        if (conditions.size() != blocks.size()) {
            throw new IllegalArgumentException(
                    "Each condition must have a corresponding block"
            );
        }

        this.conditions = List.copyOf(conditions);
        this.blocks = List.copyOf(blocks);
        this.elseBlock = elseBlock;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {

        for (int i = 0; i < conditions.size(); i++) {

            Value result = conditions.get(i).evaluate(context);

            if (result.asBoolean()) {
                return blocks.get(i).execute(context);
            }
        }

        if (elseBlock != null) {
            return elseBlock.execute(context);
        }

        return ExecutionResult.NORMAL;

    }
}