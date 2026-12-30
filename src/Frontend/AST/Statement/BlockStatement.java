package Frontend.AST.Statement;

import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;

import java.util.List;

public final class BlockStatement implements Statement {

    private final List<Statement> statements;

    public BlockStatement(List<Statement> statements) {
        this.statements = List.copyOf(statements);
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        ExecutionContext localContext = context.child();

        for (Statement statement : statements) {
            ExecutionResult result = statement.execute(localContext);

            if (result != ExecutionResult.NORMAL) {
                return result;
            }
        }

        return ExecutionResult.NORMAL;
    }
}