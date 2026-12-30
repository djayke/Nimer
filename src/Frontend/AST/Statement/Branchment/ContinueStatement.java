package Frontend.AST.Statement.Branchment;

import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;

public final class ContinueStatement implements Statement {
    @Override
    public ExecutionResult execute(ExecutionContext context) {
        return ExecutionResult.CONTINUE;
    }
}