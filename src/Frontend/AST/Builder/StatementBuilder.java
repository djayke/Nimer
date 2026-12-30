package Frontend.AST.Builder;

import Frontend.AST.Expression.AccessExpression.MemberExpression;
import Frontend.AST.Expression.AssignExpression.AssignableExpression;
import Frontend.AST.Expression.AssignExpression.AssignmentExpression;
import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.AssignExpression.LitteralExpression;
import Frontend.AST.Expression.AssignExpression.VariableExpression;
import Frontend.AST.Statement.*;
import Frontend.AST.Statement.Branchment.BreakStatement;
import Frontend.AST.Statement.Branchment.ContinueStatement;
import Frontend.AST.Statement.Branchment.ReturnStatement;
import Frontend.AST.Statement.Control.ForStatement;
import Frontend.AST.Statement.Control.IfStatement;
import Frontend.AST.Statement.Control.WhileStatement;
import Frontend.AST.Statement.Declaration.VariableDeclaration;
import Frontend.AST.Statement.SystemCall.PrintStatement;
import Frontend.AST.Statement.SystemCall.ScanStatement;
import Frontend.Antlr.TBaseVisitor;
import Frontend.Antlr.TParser;
import Runtime.Value.Value;

import java.util.ArrayList;
import java.util.List;

public class StatementBuilder extends TBaseVisitor<Statement> {

    private final ExpressionBuilder expressionBuilder;
    private final FunctionBuilder functionBuilder;
    private final ClassBuilder classBuilder;

    public StatementBuilder() {
        this.expressionBuilder = new ExpressionBuilder();
        this.functionBuilder = new FunctionBuilder(this);
        this.classBuilder = new ClassBuilder(this);
    }

    @Override
    public Statement visitClassDeclaration(TParser.ClassDeclarationContext ctx) {
        return classBuilder.visitClassDeclaration(ctx);
    }

    @Override
    public Statement visitFunctionDeclaration(TParser.FunctionDeclarationContext ctx) {
        return functionBuilder.visitFunctionDeclaration(ctx);
    }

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
    public Statement visitVariableDeclaration(TParser.VariableDeclarationContext ctx) {
        return new VariableDeclaration(
                ctx.ID().getText(),
                ctx.expr() != null ? buildExpression(ctx.expr()) : null
        );
    }

    @Override
    public Statement visitVariableAssignment(TParser.VariableAssignmentContext ctx) {
        return new ExpressionStatement(
                new AssignmentExpression(
                        new VariableExpression(
                                ctx.ID().getText(),
                                ctx.getStart().getLine()
                        ),
                        buildExpression(ctx.expr())
                )
        );
    }

    @Override
    public Statement visitPropertyAssignment(TParser.PropertyAssignmentContext ctx) {
        AssignableExpression target = new MemberExpression(
                expressionBuilder.visit(ctx.primaryExpression()),
                new LitteralExpression(
                        Value.string(ctx.ID().getText())
                )
        );

        return new ExpressionStatement(
                new AssignmentExpression(
                        target,
                        buildExpression(ctx.expr())
                )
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
                visit(ctx.variableDeclaration()),
                buildExpression(ctx.expr()),
                visit(ctx.assignmentStatement()),
                buildBlock(ctx.block())
        );
    }


    @Override
    public Statement visitReturnStatement(TParser.ReturnStatementContext ctx) {
        return new ReturnStatement(
                ctx.expr() == null
                ? null
                : buildExpression(ctx.expr())
        );
    }

    @Override
    public Statement visitPrintStatement(TParser.PrintStatementContext ctx) {
        return new PrintStatement(buildExpression(ctx.expr()));
    }

    @Override
    public Statement visitScanStatement(TParser.ScanStatementContext ctx) {
        return new ScanStatement(new VariableExpression(
                ctx.ID().getText(),
                ctx.getStart().getLine()
        ));
    }

    @Override
    public Statement visitBreakStatement(TParser.BreakStatementContext ctx) {
        return new BreakStatement();
    }

    @Override
    public Statement visitContinueStatement(TParser.ContinueStatementContext ctx) {
        return new ContinueStatement();
    }

    private Expression buildExpression(TParser.ExprContext context) {
        return expressionBuilder.visit(context);
    }

    public BlockStatement buildBlock(TParser.BlockContext ctx) {
        return new BlockStatement(buildStatements(ctx.statement()));
    }

    private List<Statement> buildStatements(List<TParser.StatementContext> contexts) {
        return contexts.stream()
                .map(this::visit)
                .toList();
    }

}