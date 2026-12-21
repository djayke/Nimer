package AST.Expression.TypeExpression.Type;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Interface.Evaluable;
import AST.SymbolTable.AbstractSyntaxTree;

public class VariableExpression extends Expression implements Evaluable {

    private final String id;
    private final AbstractSyntaxTree ast;

    public VariableExpression(String ctx, AbstractSyntaxTree abstractSyntaxTree)
    {
        id = ctx;
        ast = abstractSyntaxTree;
    }

    @Override
    public Value evaluate() {
        Value value = ast.table.getVariable(id).getValue();

        if(value == null) {
            throw new RuntimeException("No such id" + id);
        }

        return value;
    }
}
