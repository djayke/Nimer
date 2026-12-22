package AST.Statement.MemoryAccessStatement;

import AST.Expression.Expression;
import AST.Node.SymbolTable.Value;
import AST.Node.SymbolTable.ExecutionContext;
import AST.Statement.Statement;

public class DeclareStatement implements Statement {

    private final String id;
    private final Expression initializer;

    public DeclareStatement(String id, Expression initialize) {
        this.id = id;
        this.initializer = initialize;
    }

    @Override
    public void execute(ExecutionContext context) {
        Value value = initializer != null
                ? initializer.evaluate(context)
                : Value.NULL;

        context.symbol().declareVariable(id, value);
    }
}
