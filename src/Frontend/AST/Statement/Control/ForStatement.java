package Frontend.AST.Statement.Control;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Statement.BlockStatement;
import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;

public final class ForStatement extends LoopStatement {

    private final Statement initialization;
    private final Statement increment;

    public ForStatement(
            Statement initialization,
            Expression condition,
            Statement increment,
            BlockStatement block) {

        super(condition, block);

        this.initialization = initialization;
        this.increment = increment;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {

        ExecutionContext loopContext = context.child();

        ExecutionResult result = initialization.execute(loopContext);

        if (result != ExecutionResult.NORMAL) {
            return result;
        }

        while (condition.evaluate(loopContext).asBoolean()) {

            result = block.execute(loopContext);

            if (result.getType() == ExecutionResult.Type.BREAK) {
                return ExecutionResult.NORMAL;
            }

            if (result.getType() == ExecutionResult.Type.RETURN) {
                return result;
            }

            // NORMAL et CONTINUE passent tous deux par l'incrémentation.
            result = increment.execute(loopContext);

            if (result != ExecutionResult.NORMAL) {
                return result;
            }
        }

        return ExecutionResult.NORMAL;
    }
}