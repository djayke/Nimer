package AST.Expression.MemoryAllocationExpression;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.SymbolTable.AbstractSyntaxTreeOld;

public class DeclarationExpression extends Expression {

    private final String id;
    private final AbstractSyntaxTreeOld ast;

    public DeclarationExpression(String id, AbstractSyntaxTreeOld abstractSyntaxTree) {
        this.id = id;
        this.ast = abstractSyntaxTree;
    }
    @Override
    public Value evaluate() {
        ast.table.declareVariable(id);
        return Value.VOID;
    }
}
