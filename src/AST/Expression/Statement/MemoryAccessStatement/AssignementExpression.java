package AST.Expression.Statement.MemoryAccessStatement;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.ExecutionContext;

public class AssignementExpression extends Expression {
    private final String id;
    private final Expression expression;

    public AssignementExpression(String id, Expression statementExpression) {
         this.id = id;
         this.expression = statementExpression;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value value = evaluateExpression(expression,context);
        return context.symbol().assignVariable(id, value);
    }

}

