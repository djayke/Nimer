package AST.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Node.SymbolTable.ExecutionContext;
import AST.Statement.BlockStatement;

public class WhileStatement extends LoopStatement {
    public WhileStatement(Expression condition, BlockStatement block) {
        super(condition,block);
    }

    @Override
    public void execute(ExecutionContext context) {
        ExecutionContext loopContext = context.child();
        while (condition.evaluate(loopContext).asBoolean()) {
            block.execute(loopContext);
        }
    }
}