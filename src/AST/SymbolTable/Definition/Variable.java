package AST.SymbolTable.Definition;
import AST.Expression.TypeExpression.Type.TypeExpression;
import AST.Expression.Value;

public class Variable {
    private final TypeExpression type;
    private Value value;

    public Variable(TypeExpression type) {
        this.type = type;
    }

    public TypeExpression getType() {
        return type;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }
}