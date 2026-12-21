package AST.Expression.TypeExpression.Type.Primitif;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.ExecutionContext;

public class VariableExpression extends Expression  {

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
