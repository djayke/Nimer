package AST.Statement.MemoryStatement;

import AST.Expression.TypeExpression.Type.Type;
import AST.Expression.Value;
import AST.Statement.StatementExpression;
import AST.AbstractSyntaxTree;

public class DeclarationExpression extends StatementExpression {

    private final String id;
    private final Type type;
    private final AbstractSyntaxTree ast;

    public DeclarationExpression(String id, Type type, AbstractSyntaxTree abstractSyntaxTree) {
        this.id = id;
        this.type = type;
        this.ast = abstractSyntaxTree;
    }
    @Override
    public Value evaluate() {
        ast.table.declareVariable(id, type);
        return Value.VOID;
    }
}
