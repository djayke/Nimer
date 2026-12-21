package AST.Expression.TypeExpression.Operation;

import AST.Expression.Expression;
import AST.Interface.ExecutionContext;

import AST.Expression.TypeExpression.Operation.Binary.BinaryExpression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.Unary.UnaryExpression;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.Value;

public abstract class OperationExpression extends Expression implements BinaryExpression, UnaryExpression {
    protected final Expression left;
    protected final Expression right;
    protected final Expression operand;

    protected final BinaryOperator binaryOperator;
    protected final UnaryOperator unaryOperator;

    // Constructeur Prive
    private OperationExpression(
            Expression left,
            Expression right,
            Expression operand,
            BinaryOperator binaryOperator,
            UnaryOperator unaryOperator) {

        this.left = left;
        this.right = right;
        this.operand = operand;
        this.binaryOperator = binaryOperator;
        this.unaryOperator = unaryOperator;
    }


    // Constructeur binaire
    protected OperationExpression(
            Expression left,
            Expression right,
            BinaryOperator operator) {

        this(left, right, null, operator, null);
    }

    // Constructeur unaire
    protected OperationExpression(
            Expression operand,
            UnaryOperator operator) {

        this(null, null, operand, null, operator);
    }

    @Override
    public Expression getLeft() {
        return this.left;
    }

    @Override
    public Expression getRight() {
        return this.right;
    }

    @Override
    public Expression getOperand() {
        return this.operand;
    }

    @Override
    public BinaryOperator getBinaryOperator() {
        return this.binaryOperator;
    }

    @Override
    public UnaryOperator getUnaryOperator() {
        return this.unaryOperator;
    }

    @Override
    public final Value evaluate(ExecutionContext context) {
        if(getBinaryOperator() != null)
            return evaluateBinary(context);
        if(getUnaryOperator() != null)
            return evaluateUnary(context);

        throw new IllegalStateException("OperationExpression has no defined operation");
    }

    protected Value evaluateBinary(ExecutionContext context) {
        return evaluateOperation(
                evaluateExpression(getLeft(), context),
                evaluateExpression(getRight(), context)
        );
    }

    protected Value evaluateUnary(ExecutionContext context) {
        return evaluateOperation(
                evaluateExpression(getOperand(), context)
        );
    }


}