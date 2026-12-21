package AST.Expression.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Expression.Statement.FunctionStatement.BlockExpression;

public abstract class LoopStatementExpression extends Expression {

    protected final Expression condition;
    protected final BlockExpression block;

    protected LoopStatementExpression(Expression condition, BlockExpression block) {
        this.condition = condition;
        this.block = block;
    }

}
