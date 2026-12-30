package Frontend.AST.Builder;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Statement.*;
import Frontend.Antlr.TBaseVisitor;
import Frontend.Antlr.TParser;

import java.util.ArrayList;
import java.util.List;

public class StatementBuilder extends TBaseVisitor<Statement> {

    private final ExpressionBuilder expressions = new ExpressionBuilder();

    @Override
    public Statement visitParse(TParser.ParseContext ctx) {
        return new BlockStatement(buildStatements(ctx.statement()));
    }

    @Override
    public Statement visitBlock(TParser.BlockContext ctx) {
        return buildBlock(ctx);
    }

    @Override
    public Statement visitExpressionStatement(TParser.ExpressionStatementContext ctx) {
        return new ExpressionStatement(buildExpression(ctx.expr()));
    }

    @Override
    public Statement visitDeclareStatement(TParser.DeclareStatementContext ctx) {
        return new DeclareStatement(
                ctx.ID().getText(),
                ctx.expr() != null ? buildExpression(ctx.expr()) : null
        );
    }

    @Override
    public Statement visitAssignmentStatement(TParser.AssignmentStatementContext ctx) {
        return new AssignementStatement(
                ctx.ID().getText(),
                buildExpression(ctx.expr())
        );
    }

    @Override
    public Statement visitIfStatement(TParser.IfStatementContext ctx) {

        List<Expression> conditions = new ArrayList<>();
        List<BlockStatement> blocks = new ArrayList<>();

        // IF et ELSE IF
        for (TParser.ConditionBlockContext conditionCtx
                : ctx.conditionBlock()) {

            conditions.add(buildExpression(conditionCtx.expr()));
            blocks.add(buildBlock(conditionCtx.block()));
        }

        // ELSE facultatif
        BlockStatement elseBlock = null;

        if (ctx.block() != null) {
            elseBlock = buildBlock(ctx.block());
        }

        return new IfStatement(conditions, blocks, elseBlock);
    }

    @Override
    public Statement visitWhileStatement(TParser.WhileStatementContext ctx) {
        return new WhileStatement(
                buildExpression(ctx.expr()),
                buildBlock(ctx.block())
        );
    }
    @Override
    public Statement visitForStatement(TParser.ForStatementContext ctx) {
        return new ForStatement(
                visit(ctx.declareStatement()),
                buildExpression(ctx.expr()),
                visit(ctx.assignmentStatement()),
                buildBlock(ctx.block())
        );
    }

    @Override
    public Statement visitFunctionDeclaration(TParser.FunctionDeclarationContext ctx) {
        return new FunctionDeclareSatement(
                ctx.ID().getText(),
                extractParameters(ctx),
                buildBlock(ctx.block())
        );
    }

    @Override
    public Statement visitReturnStatement(TParser.ReturnStatementContext ctx) {
        return new ReturnStatement(buildExpression(ctx.expr()));
    }

    @Override
    public Statement visitPrintStatement(TParser.PrintStatementContext ctx) {
        return new PrintStatement(buildExpression(ctx.expr()));
    }

    /**
     *
     * @param contexts
     * @return
     */
    private List<Statement> buildStatements(List<TParser.StatementContext> contexts) {
        return contexts.stream()
                .map(this::visit)
                .toList();
    }

    /**
     *
     * @param context
     * @return
     */
    private Expression buildExpression(TParser.ExprContext context) {
        return expressions.visit(context);
    }

    /**
     *
     * @param context
     * @return
     */
    private BlockStatement buildBlock(TParser.BlockContext context) {
        return new BlockStatement(buildStatements(context.statement()));
    }

    /**
     * Extract Parameter
     * @param ctx
     * @return
     */
    private List<String> extractParameters(TParser.FunctionDeclarationContext ctx) {
        if (ctx.parameters() == null) {
            return List.of();
        }

        return ctx.parameters().parameter().stream()
                .map(param -> param.ID().getText())
                .toList();
    }
}