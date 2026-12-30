package Frontend.AST.Expression.OperatorExpression;

import Frontend.AST.Expression.Expression;
import Runtime.Operator.Operator;
import Runtime.Operator.Template.TemplateExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;


public class OperationExpression implements Expression {

    protected final Expression left;
    protected final Expression right;
    protected final Operator operator;
    private final int error;

    public OperationExpression(Expression left, Expression right, Operator operator, int line) {
        this.left = left;
        this.right = right;
        this.operator = operator;
        this.error = line;
    }

    public OperationExpression(Expression left, Expression right, Operator operator) {
        this(left,right,operator,-1);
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
        if (right == null)
            return TemplateExpression.evaluate(context, operator, left, error);

        return TemplateExpression.evaluate(context, operator, left, right, error);
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        if (right == null)
            return TemplateExpression.getType(context, operator, left, error);

        return TemplateExpression.getType(context, operator, left, right, error);
    }

}