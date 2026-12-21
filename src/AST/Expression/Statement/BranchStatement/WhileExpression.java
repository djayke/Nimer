package AST.Expression.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Expression.Statement.FunctionStatement.BlockExpression;
import AST.Interface.ExecutionContext;
import AST.Expression.Value;

public class WhileExpression extends LoopStatementExpression {
    public WhileExpression(Expression condition, BlockExpression block) {
        super(condition,block);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        while (evaluateExpression(condition, context).asBoolean()) {
            block.evaluate(context);
        }

        return Value.VOID;
    }
}