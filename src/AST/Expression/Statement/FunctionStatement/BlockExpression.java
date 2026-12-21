package AST.Expression.Statement.FunctionStatement;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.ExecutionContext;

import java.util.List;

public class BlockExpression extends Expression{

    private final List<Expression> expressions ;

    public BlockExpression(List<Expression> expressions) {
        this.expressions = expressions;
    }

    public Value evaluate(ExecutionContext context) {
        Value result = Value.VOID;

        for (Expression statementExpression : expressions) {
            result = evaluateExpression(statementExpression, context);
        }

        return result;
    }

}