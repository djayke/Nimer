package AST.Expression;

import java.util.List;

public class BlockExpression extends Expression {

    private final List<Expression> expressions;

    public BlockExpression(List<Expression> expressions) {
        this.expressions = expressions;
    }

    @Override
    public Value evaluate() {
        Value result = Value.VOID;

        for (Expression expression : expressions) {
            if (expression != null) {
                result = expression.evaluate();
            }
        }

        return result;
    }
}