package AST.Expression;

import AST.Node.SymbolTable.Value;
import AST.Node.SymbolTable.ExecutionContext;

public class VariableExpression implements Expression {

    private final String id;

    public VariableExpression(String ctx)
    {
        id = ctx;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        return context.symbol().getVariable(this.id);
    }

}
