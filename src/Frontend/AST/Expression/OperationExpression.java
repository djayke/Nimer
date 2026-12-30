package Frontend.AST.Expression;

import Runtime.Operator.Operator;
import Runtime.Operator.Template.TemplateExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;


public final class OperationExpression implements Expression {

    private final Expression left;
    private final Expression right;
    private final Operator operator;

    public OperationExpression(Expression left, Expression right, Operator operator) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value leftValue = left.evaluate(context);

        if (right == null) {
            return TemplateExpression.evaluate(
                    context,
                    operator,
                    leftValue
            );
        }

        Value rightValue = right.evaluate(context);

        return TemplateExpression.evaluate(
                context,
                operator,
                leftValue,
                rightValue
        );
    }
}