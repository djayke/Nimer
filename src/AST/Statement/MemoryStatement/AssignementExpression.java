package AST.Statement.MemoryStatement;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.Statement.StatementExpression;
import AST.AbstractSyntaxTree;

public class AssignementExpression extends StatementExpression {
    private final String id;
    private final Expression expression;
    private final AbstractSyntaxTree ast;

    public AssignementExpression(String id, Expression statementExpression, AbstractSyntaxTree abstractSyntaxTree) {
         this.id = id;
         this.expression = statementExpression;
         this.ast = abstractSyntaxTree;
    }

    @Override
    public Value evaluate() {
        Value value = evaluateExpression(expression);
        return ast.table.assignVariable(id, value).getValue();
    }
}

