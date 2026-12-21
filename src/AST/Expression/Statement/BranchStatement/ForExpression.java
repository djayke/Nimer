package AST.Expression.Statement.BranchStatement;

import AST.Expression.Expression;
import AST.Expression.Statement.FunctionStatement.BlockExpression;
import AST.Interface.ExecutionContext;
import AST.Expression.Value;

public class ForExpression extends LoopStatementExpression {

    private final Expression initialization;
    private final Expression increment;


    public ForExpression(
            Expression condition, BlockExpression block,
            Expression initialization, Expression increment
    )
    {
        super(condition,block);

        this.initialization = initialization;
        this.increment = increment;

    }

    @Override
    public Value evaluate(ExecutionContext context) {

        initialization.evaluate(context);

        while (evaluateExpression(condition,context).asBoolean()) {
            block.evaluate(context);
            increment.evaluate(context);
        }

        return Value.VOID;
    }
}