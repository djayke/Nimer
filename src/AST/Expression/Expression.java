package AST.Expression;

import AST.Interface.Evaluable;
import AST.Interface.ExecutionContext;

public abstract class Expression implements Evaluable {

    public Value evaluateExpression(
            Expression expression,
            ExecutionContext context) {

        return expression.evaluate(context);
    }
}