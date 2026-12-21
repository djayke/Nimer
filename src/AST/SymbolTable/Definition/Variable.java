package AST.SymbolTable.Definition;

import AST.Expression.TypeExpression.Type.Type;
import AST.Expression.Value;

public class Variable {
    private final Type type;
    private Value value;

    public Variable(Type type) {
        this.type = type;
    }

    public Type getType() {
        return type;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }
}