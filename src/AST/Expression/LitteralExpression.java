package AST.Expression;

public class LitteralExpression extends Expression{

    private final Value value;

    public LitteralExpression(Value value) {
        this.value = value;
    }

    @Override
    public Value evaluate() {
        return value;
    }
}
