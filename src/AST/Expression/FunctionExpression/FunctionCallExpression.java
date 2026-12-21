package AST.Expression.FunctionExpression;

import AST.Expression.Expression;
import AST.Expression.Value;
import AST.SymbolTable.Method;
import Antlr.TParser;
import AST.SymbolTable.AbstractSyntaxTreeOld;

import java.util.ArrayList;
import java.util.List;

public class FunctionCallExpression extends Expression {

    private final String id;
    private final AbstractSyntaxTreeOld ast;
    private final List<Expression> arguments = new ArrayList<>();

    public FunctionCallExpression(TParser.FuncAtomContext ctx, AbstractSyntaxTreeOld abstractSyntaxTree)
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
        List<Value> values = new ArrayList<>();

        for(Expression arg : arguments){
            values.add(arg.evaluate());
        }

        Method method = ast.table.getFunction(id);

        if (method == null) {
            throw new RuntimeException("Function not declared: " + id);
        }

        return method.call(values, ast);

    }
}
