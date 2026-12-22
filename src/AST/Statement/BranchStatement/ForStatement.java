package AST.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Node.SymbolTable.ExecutionContext;
import AST.Statement.BlockStatement;
import AST.Statement.Statement;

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