package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;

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