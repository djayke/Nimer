package AST.Statement.MemoryStatement;

import AST.Expression.Value;
import AST.Statement.StatementExpression;
import AST.AbstractSyntaxTree;

public class DeclarationExpression extends StatementExpression {

    private final String id;
    private final AbstractSyntaxTree ast;

    public DeclarationExpression(String id, AbstractSyntaxTree abstractSyntaxTree) {
        this.id = id;
        this.ast = abstractSyntaxTree;
    }
    @Override
    public Value evaluate() {
        ast.table.declareVariable(id);
        return Value.VOID;
    }
}
