package AST.Expression.Statement.MemoryAccessStatement;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.ExecutionContext;

public class DeclarationExpression extends Expression {

    private final String id;
    private final AssignementExpression assignExpr;

    public DeclarationExpression(String id, AssignementExpression assignExpr) {
        this.id = id;
        this.assignExpr = assignExpr;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        context.symbol().declareVariable(id);

        if (assignExpr != null) {
            Value value = evaluateExpression(assignExpr, context);
            return context.symbol().assignVariable(id, value);
        }

        return Value.VOID;
    }

}
