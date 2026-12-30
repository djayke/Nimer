package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;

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