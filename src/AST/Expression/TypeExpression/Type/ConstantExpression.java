package AST.Expression.TypeExpression.Type;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.Evaluable;

public class ConstantExpression extends Expression implements Evaluable {

    private final Value value;

    public ConstantExpression(Value value) {
        this.value = value;
    }

    public Value getValue() {
        return value;
    }

    @Override
    public Value evaluate() { return value; }
}
