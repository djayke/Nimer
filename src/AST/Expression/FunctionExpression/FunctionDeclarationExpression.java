package AST.Expression.FunctionExpression;

import AST.Expression.ControlFlowExpression.BlockExpression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.TypeExpression.Type.Type;
import AST.Expression.Value;
import AST.SymbolTable.AbstractSyntaxTree;
import AST.SymbolTable.Parameter;
import Antlr.TParser;
import AST.SymbolTable.Method;

import java.util.ArrayList;
import java.util.List;

public class FunctionDeclarationExpression extends StatementExpression {

    private final String id;
    private final AbstractSyntaxTree ast;
    private final List<Parameter> parameters = new ArrayList<>();
    private final BlockExpression blockExpr;
    private final ReturnExpression returnExpr;

    public FunctionDeclarationExpression(TParser.FunctionDeclarationContext ctx, AbstractSyntaxTree abstractSyntaxTree) {
        this.id = ctx.ID().getText();   // function name
        this.ast = abstractSyntaxTree;
        this.blockExpr = (BlockExpression) ast.visit(ctx.block());
        this.returnExpr = (ReturnExpression) ast.visit(ctx.returnStatement());

        // Parameters
        if(ctx.parameters() != null)
            for(var param : ctx.parameters().parameter()){
                Type type = switch (param.type.getType()){
                    case TParser.NUM -> Type.NUM;
                    case TParser.BOOL -> Type.BOOL;
                    case TParser.TEXT -> Type.TEXT;
                    default -> throw new IllegalArgumentException("Unknown parameter type");
                };
                parameters.add(new Parameter(param.ID().getText(), type));
            }
    }

    @Override
    public Value evaluate() {
        ast.table.addFunc(id, new Method(parameters, blockExpr, returnExpr));
        return Value.VOID;
    }
}
