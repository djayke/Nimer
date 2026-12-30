package Frontend.AST.Statement.Control;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Statement.BlockStatement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;

public class WhileStatement extends LoopStatement {

    public WhileStatement(Expression condition, BlockStatement block) {
        super(condition, block);
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        ExecutionContext loopContext = context.child();

        while (condition.evaluate(loopContext).asBoolean()) {
            ExecutionResult result = block.execute(loopContext);

            if (result.getType() == ExecutionResult.Type.BREAK) {
                return ExecutionResult.NORMAL;
            }

            if (result.getType() == ExecutionResult.Type.RETURN) {
                return result;
            }
        }

        return ExecutionResult.NORMAL;
    }
}