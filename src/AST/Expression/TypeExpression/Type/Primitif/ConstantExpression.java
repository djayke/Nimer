package AST.Expression.TypeExpression.Type.Primitif;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.ExecutionContext;

public class ConstantExpression extends Expression {

    private final Value value;

    public ConstantExpression(Value value) {
        this.value = value;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        return value;
    }
}
