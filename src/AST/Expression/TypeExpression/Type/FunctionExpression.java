package AST.Expression.TypeExpression.Type;

import AST.Statement.BranchStatement.FunctionStatement.ReturnExpression;
import AST.Statement.BranchStatement.BlockExpression;
import AST.Statement.StatementExpression;
import AST.Expression.Value;
import AST.AbstractSyntaxTree;
import AST.SymbolTable.Definition.Parameter;
import Antlr.TParser;
import AST.SymbolTable.Definition.Method;

import java.util.ArrayList;
import java.util.List;

public class FunctionExpression extends StatementExpression {

    private final String id;
    private final AbstractSyntaxTree ast;
    private final List<Parameter> parameters = new ArrayList<>();
    private final BlockExpression blockExpr;
    private final ReturnExpression returnExpr;

    public FunctionExpression(TParser.FunctionDeclarationContext ctx, AbstractSyntaxTree abstractSyntaxTree) {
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
