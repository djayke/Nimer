package AST.Expression.FunctionExpression;

import AST.Expression.BlockExpression;
import AST.Expression.Expression;
import AST.Expression.Value;
import AST.SymbolTable.AbstractSyntaxTree;
import Antlr.TParser;
import AST.SymbolTable.AbstractSyntaxTreeOld;
import AST.SymbolTable.Method;

import java.util.ArrayList;
import java.util.List;

public class FunctionExpression extends Expression {

    private final String id;
    private final AbstractSyntaxTree ast;
    private final List<String> parameters = new ArrayList<>();
    private final BlockExpression blockExpr;
    private final ReturnExpression returnExpr;

//    public FunctionExpression(TParser.MethodContext ctx, AbstractSyntaxTreeOld abstractSyntaxTree) {
//        this.id = ctx.ID().getText();   // function name
//        this.ast = abstractSyntaxTree;
//        this.block = ctx.block();
//        this.returnContext = ctx.return_();
//
//        // Parameters
//        if(ctx.parameters() != null)
//            for(var param : ctx.parameters().ID())
//                parameters.add(param.getText());
//
//    }

    public FunctionExpression(TParser.FunctionDeclarationContext ctx, AbstractSyntaxTree abstractSyntaxTree) {
        this.id = ctx.ID().getText();   // function name
        this.ast = abstractSyntaxTree;
        this.block = ctx.block();
        this.returnContext = ctx.returnStatement();

        // Parameters
        if(ctx.parameters() != null)
            for(var param : ctx.parameters().ID())
                parameters.add(param.getText());
    }

    @Override
    public Value evaluate() {
        ast.table.addFunc(id, new Method(parameters, blockExpr, returnExpr));
        return Value.VOID;
    }
}
