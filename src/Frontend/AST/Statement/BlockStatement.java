package Frontend.AST.Statement;

import Runtime.Context.ExecutionContext;

import java.util.List;

public final class BlockStatement implements Statement {

    private final List<Statement> statements;

    public BlockStatement(List<Statement> statements) {
        this.statements = List.copyOf(statements);
    }

    @Override
    public void execute(ExecutionContext context) {
        ExecutionContext localContext = context.child();

        for (Statement statement : statements) {
            statement.execute(localContext);
        }
    }
}