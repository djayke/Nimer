package AST.Statement.MemoryAccessStatement;

import AST.Expression.Expression;
import AST.Node.SymbolTable.Value;
import AST.Node.SymbolTable.ExecutionContext;
import AST.Statement.Statement;

public class AssignementStatement implements Statement {
    private final String id;
    private final Expression expression;

    public AssignementStatement(String id, Expression expression) {
        this.id = id;
        this.expression = expression;
    }

    @Override
    public void execute(ExecutionContext context) {
        Value value = expression.evaluate(context);
        context.symbol().assignVariable(id, value);
    }
}

