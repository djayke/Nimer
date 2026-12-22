package AST.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Statement.BlockStatement;
import AST.Statement.Statement;

public abstract class LoopStatement implements Statement {

    protected final Expression condition;
    protected final BlockStatement block;

    protected LoopStatement(
            Expression condition,
            BlockStatement block) {

        this.condition = condition;
        this.block = block;
    }
}