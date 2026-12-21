package AST.Statement.BranchStatement.FunctionStatement;

import AST.Expression.Expression;
import AST.Statement.StatementExpression;
import AST.Expression.Value;
import AST.AbstractSyntaxTree;
import AST.SymbolTable.Definition.Method;
import Antlr.TParser;

import java.util.ArrayList;
import java.util.List;

public class FunctionCallExpression extends StatementExpression {

    private final String id;
    private final AbstractSyntaxTree ast;
    private final List<Expression> arguments = new ArrayList<>();

    public FunctionCallExpression(TParser.FunctionCallContext ctx, AbstractSyntaxTree abstractSyntaxTree)
    {
        this.id = ctx.ID().getText();
        this.ast = abstractSyntaxTree;

        if (ctx.arguments() != null) {
            for (var expr : ctx.arguments().expr()) {
                arguments.add(ast.visit(expr));
            }
        }
    }

    @Override
    public Value evaluate() {
        Method method = ast.table.getFunction(id);

        if (method == null) {
            throw new RuntimeException("Function not declared: " + id);
        }

        List<Value> values = new ArrayList<>();

        for(Expression arg : arguments){
            values.add(evaluateExpression(arg));
        }

        return method.call(values, ast);

    }
}
