package AST.Expression.TypeExpression.Type.Function;

import AST.Expression.Expression;
import AST.SymbolTable.Method;
import AST.Expression.Statement.FunctionStatement.BlockExpression;
import AST.Expression.Statement.FunctionStatement.ReturnExpression;
import AST.Interface.ExecutionContext;
import AST.Expression.Value;
import AST.AbstractSyntaxTree;
import AST.SymbolTable.Parameter;
import Antlr.TParser;

public class FunctionExpression extends Expression {

    private final Method func;

    public FunctionExpression(TParser.FunctionDeclarationContext ctx, AbstractSyntaxTree ast) {
        this.func = new Method(
                ctx.ID().getText(),
                extractParameters(ctx),
                (BlockExpression) ast.visit(ctx.block()),
                extractReturn(ctx, ast)
        );
    }

    private static Parameter extractParameters(TParser.FunctionDeclarationContext ctx) {
        Parameter parameters = new Parameter();

        if (ctx.parameters() != null) {
            for (var param : ctx.parameters().parameter()) {
                parameters.add(param.ID().getText());
            }
        }

        return parameters;
    }

    private static ReturnExpression extractReturn(TParser.FunctionDeclarationContext ctx, AbstractSyntaxTree ast) {
        return ctx.returnStatement() != null
                ? (ReturnExpression) ast.visit(ctx.returnStatement())
                : null;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        context.symbol().addFunction(func);
        return Value.VOID;
    }
}