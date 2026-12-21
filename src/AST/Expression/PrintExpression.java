package AST.Expression;

public class PrintExpression extends Expression{

    private final Expression expression;

    public PrintExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public Value evaluate() {
        Value value = expression.evaluate();
        System.out.println(value);
        return value;
    }
}
