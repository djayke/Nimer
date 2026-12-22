package AST.Expression;

import AST.Node.SymbolTable.Value;
import AST.Node.SymbolTable.ExecutionContext;

public class ConstantExpression implements Expression {

    private final Value value;

    public ConstantExpression(Value value) {
        this.value = value;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        return value;
    }
}
