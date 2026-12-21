package AST.Expression.MemoryAllocationExpression;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.SymbolTable.AbstractSyntaxTreeOld;

public class IdentifierExpression extends Expression {

    String id;
    AbstractSyntaxTreeOld ast;

    public IdentifierExpression(String ctx, AbstractSyntaxTreeOld abstractSyntaxTree)
    {
        id = ctx;
        ast = abstractSyntaxTree;
    }

    @Override
    public Value evaluate() {
        Value value = ast.table.getVariable(id);

        if(value == null) {
            throw new RuntimeException("No such id" + id);
        }

        return value;
    }
}
