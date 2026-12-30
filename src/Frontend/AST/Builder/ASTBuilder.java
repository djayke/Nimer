package Frontend.AST.Builder;


import Frontend.AST.AbstractSyntaxTree;
import Frontend.AST.Expression.ConstantExpression;
import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.OperationExpression;
import Runtime.Operator.Operator;
import Frontend.AST.Expression.VariableExpression;
import Frontend.AST.Node;
import Runtime.Value.Value;
import Frontend.AST.Statement.*;
import Frontend.AST.Statement.ForStatement;
import Frontend.AST.Statement.IfStatement;
import Frontend.AST.Statement.WhileStatement;
import Frontend.AST.Statement.AssignementStatement;
import Frontend.AST.Statement.DeclareStatement;
import Frontend.AST.Expression.FunctionCallExpression;
import Frontend.Antlr.TBaseVisitor;
import Frontend.Antlr.TParser;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.ArrayList;
import java.util.List;

public class ASTBuilder extends TBaseVisitor<Node> {

    /**
     * Build statement for block
     * @param contexts
     * @return
     */
    private List<Statement> buildStatements(
            List<TParser.StatementContext> contexts) {

        List<Statement> statements = new ArrayList<>();

        for (TParser.StatementContext context : contexts) {
            Node node = visit(context);

            if (node instanceof Statement statement) {
                statements.add(statement);
            }
        }

        return statements;
    }


    private Statement buildStatement(ParseTree tree) {
        Node node = visit(tree);

        if (!(node instanceof Statement statement)) {
            throw new IllegalStateException(
                    "Expected Statement: " + tree.getText()
            );
        }

        return statement;
    }

    private Expression buildExpression(ParseTree tree) {

        Node node = visit(tree);

        if (!(node instanceof Expression expression)) {
            throw new IllegalStateException(
                    "Expected Expression: " + tree.getText()
            );
        }

        return expression;
    }

    public AbstractSyntaxTree build(ParseTree tree) {
        Node node = visit(tree);

        if (!(node instanceof Statement statement)) {
            throw new IllegalStateException(
                    "AST root must be a Statement"
            );
        }

        return new AbstractSyntaxTree(statement);
    }

    private List<String> extractParameters(
            TParser.FunctionDeclarationContext ctx
    ) {
        List<String> parameters = new ArrayList<>();

        if (ctx.parameters() != null) {
            for (TParser.ParameterContext param :
                    ctx.parameters().parameter()) {

                parameters.add(param.ID().getText());
            }
        }

        return parameters;
    }

    @Override
    public Node visitParse(TParser.ParseContext ctx) {
        return new BlockStatement(buildStatements(ctx.statement()));
    }

    @Override
    public Node visitBlock(TParser.BlockContext ctx) {
        return new BlockStatement(buildStatements(ctx.statement()));
    }


    @Override
    public Node visitExpressionStatement(TParser.ExpressionStatementContext ctx) {
        return new ExpressionStatement(
                (Expression) visit(ctx.expr())
        );
    }

    @Override
    public Node visitDeclareStatement(TParser.DeclareStatementContext ctx) {
        String name = ctx.ID().getText();

        Expression initializer = ctx.expr() != null
                ? (Expression) visit(ctx.expr())
                : null;

        return new DeclareStatement(name, initializer);
    }

    @Override
    public Node visitAssignmentStatement(TParser.AssignmentStatementContext ctx) {
        String name = ctx.ID().getText();

        Expression expression = (Expression) visit(ctx.expr());

        return new AssignementStatement(name, expression);
    }

    @Override
    public Node visitIfStatement(TParser.IfStatementContext ctx) {

        List<Expression> conditions = new ArrayList<>();
        List<BlockStatement> blocks = new ArrayList<>();

        // IF et ELSE IF
        for (TParser.ConditionBlockContext conditionCtx
                : ctx.conditionBlock()) {

            conditions.add(buildExpression(conditionCtx.expr()));

            Node blockNode = visit(conditionCtx.block());

            if (!(blockNode instanceof BlockStatement block)) {
                throw new IllegalStateException(
                        "Expected BlockStatement"
                );
            }

            blocks.add(block);
        }

        // ELSE facultatif
        BlockStatement elseBlock = null;

        if (ctx.block() != null) {

            Node elseNode = visit(ctx.block());

            if (!(elseNode instanceof BlockStatement block)) {
                throw new IllegalStateException(
                        "Expected else block"
                );
            }

            elseBlock = block;
        }

        return new IfStatement(conditions, blocks, elseBlock);
    }

    @Override
    public Node visitWhileStatement(TParser.WhileStatementContext ctx) {
        Expression condition = buildExpression(ctx.expr());

        Node blockNode = visit(ctx.block());

        if (!(blockNode instanceof BlockStatement block)) {
            throw new IllegalStateException("Expected BlockStatement");
        }

        return new WhileStatement(condition, block);
    }

    @Override
    public Node visitForStatement(TParser.ForStatementContext ctx) {

        Statement initialization =
                buildStatement(ctx.declareStatement());

        Expression condition =
                buildExpression(ctx.expr());

        Statement increment =
                buildStatement(ctx.assignmentStatement());

        BlockStatement block =
                (BlockStatement) visit(ctx.block());

        return new ForStatement(
                initialization,
                condition,
                increment,
                block
        );
    }

    @Override
    public Node visitFunctionDeclaration(TParser.FunctionDeclarationContext ctx) {
        String name = ctx.ID().getText();

        List<String> parameters = extractParameters(ctx);

        BlockStatement body =
                (BlockStatement) visit(ctx.block());

        return new FunctionDeclareSatement(
                name,
                parameters,
                body
        );    }

    @Override
    public Node visitReturnStatement(TParser.ReturnStatementContext ctx) {
        return new ReturnStatement((Expression) visit(ctx.expr()));
    }

    @Override
    public Node visitPrintStatement(TParser.PrintStatementContext ctx) {
        return new PrintStatement((Expression) visit(ctx.expr()));
    }

    @Override
    public Node visitFunctionCall(
            TParser.FunctionCallContext ctx
    ) {
        String name = ctx.ID().getText();

        List<Expression> arguments = new ArrayList<>();

        if (ctx.arguments() != null) {
            for (TParser.ExprContext argument : ctx.arguments().expr()) {
                arguments.add((Expression) visit(argument));
            }
        }

        return new FunctionCallExpression(name, arguments);
    }

    @Override
    public Node visitExpr(TParser.ExprContext ctx) {
        return visit(ctx.logicalOrExpression());
    }

    @Override
    public Node visitLogicalOrExpression(
            TParser.LogicalOrExpressionContext ctx
    ) {
        return fold(ctx.logicalAndExpression(), ctx);
    }

    @Override
    public Node visitLogicalAndExpression(
            TParser.LogicalAndExpressionContext ctx
    ) {
        return fold(ctx.logicalNotExpression(), ctx);
    }

    @Override
    public Node visitLogicalNotExpression(
            TParser.LogicalNotExpressionContext ctx
    ) {
        if (ctx.NOT() != null) {
            return new OperationExpression(
                    buildExpression(ctx.logicalNotExpression()),
                    null,
                    Operator.NOT
            );
        }

        return visit(ctx.relationalExpression());
    }

    @Override
    public Node visitRelationalExpression(
            TParser.RelationalExpressionContext ctx
    ) {
        return fold(ctx.additiveExpression(), ctx);
    }

    @Override
    public Node visitAdditiveExpression(
            TParser.AdditiveExpressionContext ctx
    ) {
        return fold(ctx.multiplicativeExpression(), ctx);
    }

    @Override
    public Node visitMultiplicativeExpression(
            TParser.MultiplicativeExpressionContext ctx
    ) {
        return fold(ctx.unaryExpression(), ctx);
    }

    @Override
    public Node visitUnaryExpression(TParser.UnaryExpressionContext ctx) {
        if (ctx.SUB() != null) {
            return new OperationExpression(
                    buildExpression(ctx.unaryExpression()),
                    null,
                    Operator.SUB
            );
        }

        return visit(ctx.powerExpression());
    }

    @Override
    public Node visitPowerExpression(TParser.PowerExpressionContext ctx) {
        Expression left = buildExpression(ctx.primaryExpression());

        if (ctx.POW() == null) {
            return left;
        }

        return new OperationExpression(
                left,
                buildExpression(ctx.unaryExpression()),
                Operator.POW
        );
    }

    @Override
    public Node visitPrimaryExpression(TParser.PrimaryExpressionContext ctx) {
        if (ctx.constantExpr() != null) {
            return visit(ctx.constantExpr());
        }

        if (ctx.ID() != null) {
            return new VariableExpression(ctx.ID().getText());
        }

        if (ctx.expr() != null) {
            return visit(ctx.expr());
        }

        if (ctx.functionCall() != null) {
            return visit(ctx.functionCall());
        }

        throw new IllegalStateException("Unknown primary expression");
    }

    @Override
    public Node visitConstantExpr(TParser.ConstantExprContext ctx) {
        if (ctx.INT() != null || ctx.FLOAT() != null) {
            return new ConstantExpression(
                    Value.number(Double.parseDouble(ctx.getText()))
            );
        }

        if (ctx.STRING() != null) {
            String text = ctx.getText();

            return new ConstantExpression(
                    Value.string(
                            text.substring(1, text.length() - 1)
                                    .replace("\"\"", "\"")
                    )
            );
        }

        if (ctx.TRUE() != null) {
            return new ConstantExpression(Value.bool(true));
        }

        if (ctx.FALSE() != null) {
            return new ConstantExpression(Value.bool(false));
        }

        return new ConstantExpression(Value.NULL);
    }

    private Expression fold(List<? extends ParseTree> operands, ParseTree context) {
        Expression result = buildExpression(operands.get(0));

        for (int i = 1; i < operands.size(); i++) {
            Operator operator = toOperator(
                    context.getChild(i * 2 - 1).getText()
            );

            result = new OperationExpression(
                    result,
                    buildExpression(operands.get(i)),
                    operator
            );
        }

        return result;
    }

    private Operator toOperator(String token) {
        return switch (token) {
            case "+" -> Operator.ADD;
            case "-" -> Operator.SUB;
            case "*" -> Operator.MUL;
            case "/" -> Operator.DIV;
            case "%" -> Operator.MOD;
            case "^" -> Operator.POW;

            case "<" -> Operator.LESS_THAN;
            case ">" -> Operator.GREATER_THAN;
            case "<=" -> Operator.LESS_THAN_OR_EQUAL;
            case ">=" -> Operator.GREATER_THAN_OR_EQUAL;
            case "==" -> Operator.EQUAL;
            case "!=" -> Operator.NOT_EQUAL;

            case "&&" -> Operator.AND;
            case "||" -> Operator.OR;

            default -> throw new IllegalArgumentException(
                    "Unknown operator: " + token
            );
        };
    }


}
