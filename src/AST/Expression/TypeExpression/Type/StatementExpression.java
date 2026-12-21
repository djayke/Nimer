package AST.Expression.TypeExpression.Type;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.Evaluable;

public abstract class StatementExpression extends Expression implements Evaluable {

    @Override
    public abstract Value evaluate();

    protected Value evaluateExpression(Expression expression) {
        if (!(expression instanceof Evaluable evaluable)) {
            throw new IllegalStateException("Expression is not evaluatable");
        }

        return evaluable.evaluate();
    }

}