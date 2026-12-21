package AST.Expression.ControlFlowExpression;

import AST.Expression.Expression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.Value;

public class ForExpression extends StatementExpression {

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

        evaluateExpression(initialization);

        while (evaluateExpression(condition).asBoolean()) {
            evaluateExpression(block);
            evaluateExpression(increment);
        }

        return Value.VOID;
    }
}