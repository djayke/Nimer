package AST.Expression.ControlFlowExpression;

import AST.Expression.Expression;
import AST.Expression.Value;

public class ForExpression extends Expression {

    private final Expression initialization;
    private final Expression condition;
    private final Expression increment;
    private final Expression block;

    public ForExpression(
            Expression initialization,
            Expression condition,
            Expression increment,
            Expression block) {

        this.initialization = initialization;
        this.condition = condition;
        this.increment = increment;
        this.block = block;
    }

    @Override
    public Value evaluate() {

        initialization.evaluate();

        while (condition.evaluate().asBoolean()) {
            block.evaluate();
            increment.evaluate();
        }

        return Value.VOID;
    }
}