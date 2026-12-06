package Expression;

import Antlr.TParser;
import Expression.SymbolTable.AbstractSyntaxTree;

import java.util.ArrayList;
import java.util.List;

public class FunctionCallExpression extends Expression{
    String id;
    AbstractSyntaxTree abstractSyntaxTree;
    TParser.FuncAtomContext context;

    public FunctionCallExpression(TParser.FuncAtomContext ctx, AbstractSyntaxTree abstractSyntaxTree)
    {
        this.id = ctx.getText().substring(0, ctx.getText().indexOf("("));
        this.abstractSyntaxTree = abstractSyntaxTree;
        this.context = ctx;
    }

    @Override
    public Value create() {
        List<Value> arguments = new ArrayList<>();

        if (context.arguments() != null) {
            for (var expr : context.arguments().expr()) {
                arguments.add(abstractSyntaxTree.visit(expr));
            }
        }

        return abstractSyntaxTree.table
                .getFunction(id)
                .call(arguments, abstractSyntaxTree);
    }
}
