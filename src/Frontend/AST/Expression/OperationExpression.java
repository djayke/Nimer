package Frontend.AST.Expression;

import Runtime.Operator.Operator;
import Runtime.Operator.Template.TemplateExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;


public final class OperationExpression implements Expression {

    private final Expression left;
    private final Expression right;
    private final Operator operator;
    private final int error;

    public OperationExpression(Expression left, Expression right, Operator operator, int line) {
        this.left = left;
        this.right = right;
        this.operator = operator;
        this.error = line;
    }

    public Expression getLeft() {
        return left;
    }

    public Expression getRight() {
        return right;
    }

    public Operator getOperator() {
        return operator;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value leftValue = left.evaluate(context);

        if (right == null) {
            return TemplateExpression.evaluate(
                    context,
                    operator,
                    leftValue,
                    error
            );
        }

        Value rightValue = right.evaluate(context);

        return TemplateExpression.evaluate(
                context,
                operator,
                leftValue,
                rightValue,
                error
        );
    }
}