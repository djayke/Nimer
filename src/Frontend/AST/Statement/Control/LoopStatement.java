package Frontend.AST.Statement.Control;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Statement.BlockStatement;
import Frontend.AST.Statement.Statement;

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