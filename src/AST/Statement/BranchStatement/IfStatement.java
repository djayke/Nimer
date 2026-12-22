package AST.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Node.SymbolTable.ExecutionContext;
import AST.Node.SymbolTable.Value;
import AST.Statement.BlockStatement;
import AST.Statement.Statement;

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
    public void execute(ExecutionContext context) {

        for (int i = 0; i < conditions.size(); i++) {

            Value result = conditions.get(i).evaluate(context);

            if (result.asBoolean()) {
                blocks.get(i).execute(context);
                return;
            }
        }

        if (elseBlock != null) {
            elseBlock.execute(context);
        }
    }
}