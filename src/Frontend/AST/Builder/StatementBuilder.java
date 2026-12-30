package Frontend.AST.Builder;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.LitteralExpression;
import Frontend.AST.Expression.OperationExpression;
import Frontend.AST.Expression.VariableExpression;
import Frontend.AST.Statement.*;
import Frontend.Antlr.TBaseVisitor;
import Frontend.Antlr.TParser;
import Runtime.Function.Method;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class StatementBuilder extends TBaseVisitor<Statement> {

    private final ExpressionBuilder expressionBuilder = new ExpressionBuilder();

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
    public Statement visitVariableAssignment(
            TParser.VariableAssignmentContext ctx) {

        return new AssignementStatement(
                ctx.ID().getText(),
                buildExpression(ctx.expr()),
                ctx.getStart().getLine()
        );
    }

    @Override
    public Statement visitPropertyAssignment(TParser.PropertyAssignmentContext ctx) {
        Expression target = new OperationExpression(
                expressionBuilder.visit(ctx.primaryExpression()),
                new LitteralExpression(Value.string(ctx.ID().getText())),
                Operator.MEMBER_REFERENCE,
                ctx.getStart().getLine()
        );

        Expression assignment = new OperationExpression(
                target,
                buildExpression(ctx.expr()),
                Operator.MEMBER_ASSIGNMENT,
                ctx.getStart().getLine()
        );

        return new ExpressionStatement(assignment);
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
                extractParameters(ctx.parameters()),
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

    @Override
    public Statement visitClassDeclaration(TParser.ClassDeclarationContext ctx) {
        List<Method> constructors = new ArrayList<>();
        List<Statement> properties = new ArrayList<>();
        List<Method> methods = new ArrayList<>();

        for (TParser.ClassMemberContext member : ctx.classMember()) {

            if (member.functionDeclaration() != null) {
                methods.add(buildMethod(member.functionDeclaration()));

            } else if (member.constructorDeclaration() != null) {
                constructors.add(buildConstructor(member.constructorDeclaration()));

            } else {
                properties.add(visit(member));
            }
        }

        return new ClassDeclaration(
                ctx.ID(0).getText(),
                ctx.ID().size() > 1 ? ctx.ID(1).getText() : null,
                properties,
                methods,
                constructors
        );
    }
    @Override
    public Statement visitClassMember(TParser.ClassMemberContext ctx) {
        return visit(ctx.getChild(0));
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
        return expressionBuilder.visit(context);
    }

    /**
     *
     * @param context
     * @return
     */
    private BlockStatement buildBlock(TParser.BlockContext context) {
        return new BlockStatement(buildStatements(context.statement()));
    }

    private Method buildConstructor(
            TParser.ConstructorDeclarationContext ctx) {

        return new Method(
                ctx.ID().getText(),
                extractParameters(ctx.parameters()),
                buildBlock(ctx.block())
        );
    }

    private Method buildMethod(TParser.FunctionDeclarationContext ctx) {
        return new Method(
                ctx.ID().getText(),
                extractParameters(ctx.parameters()),
                buildBlock(ctx.block())
        );
    }
    /**
     * Extract Parameter
     * @param ctx
     * @return
     */
    private List<String> extractParameters(TParser.ParametersContext ctx) {
        if (ctx == null) {
            return List.of();
        }

        List<String> parameters = ctx.parameter().stream()
                .map(param -> param.ID().getText())
                .toList();

        if (parameters.size() != new HashSet<>(parameters).size()) {
            throw new IllegalArgumentException("Duplicate parameter");
        }

        return parameters;
    }
}