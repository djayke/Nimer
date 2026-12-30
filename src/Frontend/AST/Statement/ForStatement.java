package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;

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
    public void execute(ExecutionContext context) {
        ExecutionContext loopContext = context.child();
        initialization.execute(loopContext);

        while (condition.evaluate(loopContext).asBoolean()) {
            block.execute(loopContext);
            increment.execute(loopContext);
        }
    }
}