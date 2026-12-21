package AST.Expression.MemoryAllocationExpression;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.SymbolTable.AbstractSyntaxTreeOld;

public class AssignementExpression extends Expression {
    private final String id;
    private final Expression expression;
    private final AbstractSyntaxTreeOld ast;

    public AssignementExpression(String id,Expression expression, AbstractSyntaxTreeOld abstractSyntaxTree) {
         this.id = id;
         this.expression = expression;
         this.ast = abstractSyntaxTree;
    }

    @Override
    public Value evaluate() {
        Value value = expression.evaluate();
        return ast.table.assignVariable(id, value);
    }
}

