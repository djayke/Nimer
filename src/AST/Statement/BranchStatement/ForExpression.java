package AST.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Statement.StatementExpression;
import AST.Expression.Value;

public class ForExpression extends ControlExpression {

    private final StatementExpression initialization;
    private final Expression condition;
    private final StatementExpression increment;
    private final StatementExpression block;

    public ForExpression(
            StatementExpression initialization,
            Expression condition,
            StatementExpression increment,
            StatementExpression block) {

        this.initialization = initialization;
        this.condition = condition;
        this.increment = increment;
        this.block = block;
    }

    @Override
    public Value evaluate() {

        initialization.evaluate();

        while (evaluateExpression(condition).asBoolean()) {
            block.evaluate();
            increment.evaluate();
        }

        return Value.VOID;
    }
}