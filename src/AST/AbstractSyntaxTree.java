package AST;

import AST.Expression.*;
import AST.Expression.ControlFlowExpression.BlockExpression;
import AST.Expression.ControlFlowExpression.ForExpression;
import AST.Expression.ControlFlowExpression.IfExpression;
import AST.Expression.ControlFlowExpression.WhileExpression;
import AST.Expression.FunctionExpression.FunctionCallExpression;
import AST.Expression.FunctionExpression.FunctionDeclarationExpression;
import AST.Expression.FunctionExpression.ReturnExpression;
import AST.Expression.MemoryAllocationExpression.AssignementExpression;
import AST.Expression.TypeExpression.Type.ConstantExpression;
import AST.Expression.MemoryAllocationExpression.DeclarationExpression;
import AST.Expression.TypeExpression.Type.VariableExpression;
import AST.Expression.SystemCallExpression.PrintExpression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.TypeExpression.Type.ArithmeticExpression;
import AST.Expression.TypeExpression.Type.BooleanExpression;
import AST.Expression.TypeExpression.Type.StatementExpression;
import AST.Expression.TypeExpression.Type.Type;
import Antlr.TBaseVisitor;
import Antlr.TParser;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.ArrayList;
import java.util.List;

public class AbstractSyntaxTree extends TBaseVisitor<Expression> {

    // store variables (there's only one global scope!)
    public TableSymbol table = new TableSymbol();



    @Override
    public Expression visitParse(TParser.ParseContext ctx) {
        return visit(ctx.block());
    }

    @Override
    public StatementExpression visitBlock(TParser.BlockContext ctx) {
        List<Expression> expressions = new ArrayList<>();

        for (TParser.StatementContext statement : ctx.statement()) {
            Expression expression = visit(statement);

            if (expression != null) {
                expressions.add(expression);
            }
        }

        return new BlockExpression(expressions);
    }

    @Override
    public Expression visitBlockStatement(TParser.BlockStatementContext ctx) {
        return visit(ctx.block());
    }

    @Override
    public StatementExpression visitAssignmentStatement(TParser.AssignmentStatementContext ctx) {
        Expression expression = visit(ctx.expr());
        return new AssignementExpression(ctx.ID().getText(), expression, this);
    }


    @Override
    public StatementExpression visitDeclareStatement(TParser.DeclareStatementContext ctx) {
        String identifier = ctx.ID().getText();
        return new DeclarationExpression(identifier, this);

//        return switch (ctx..type.getType()) {
//            case TParser.NUM -> new DeclarationExpression(identifier, TypeExpression.NUM, this);
//            case TParser.BOOL -> new DeclarationExpression(identifier, TypeExpression.BOOL, this);
//            case TParser.TEXT -> new DeclarationExpression(identifier, TypeExpression.TEXT, this);
//            default -> throw new IllegalArgumentException("Unknown type");
//        };
    }

    // if override
    @Override
    public StatementExpression visitIfStatement(TParser.IfStatementContext ctx) {
        List<Expression> conditions = new ArrayList<>();
        List<StatementExpression> blocks = new ArrayList<>();

        for (TParser.Condition_blockContext condition : ctx.condition_block()) {
            conditions.add(visit(condition.expr()));
            blocks.add(((StatementExpression)visit(condition.blockStatement())));
        }

        StatementExpression elseBlock = ctx.blockStatement() != null
                ? (StatementExpression) visit(ctx.blockStatement())
                : null;

        return new IfExpression(conditions, blocks, elseBlock);
    }

    // while override
    @Override
    public StatementExpression visitWhileStatement(TParser.WhileStatementContext ctx) {
        Expression condition = visit(ctx.expr());
        StatementExpression block = (StatementExpression) visit(ctx.blockStatement());

        return new WhileExpression(condition, block);
    }

    @Override
    public StatementExpression visitForStatement(TParser.ForStatementContext ctx) {

        StatementExpression initialization = (StatementExpression) visit(ctx.assignmentStatement(0));
        Expression condition = visit(ctx.expr());
        StatementExpression increment = (StatementExpression) visit(ctx.assignmentStatement(1));
        StatementExpression block = (StatementExpression) visit(ctx.blockStatement());

        return new ForExpression(
                initialization,
                condition,
                increment,
                block
        );
    }

    @Override
    public ReturnExpression visitReturnStatement(TParser.ReturnStatementContext ctx) {
        Expression statementExpression = visit(ctx.expr());
        return new ReturnExpression(statementExpression);
    }

    @Override
    public StatementExpression visitPrintStatement(TParser.PrintStatementContext ctx) {
        Expression statementExpression = visit(ctx.expr());
        return new PrintExpression(statementExpression);
    }

    @Override
    public Expression visitFunctionCallStatement(TParser.FunctionCallStatementContext ctx) {
        return visit(ctx.functionCall());
    }

    @Override
    public StatementExpression visitFunctionCall(TParser.FunctionCallContext ctx) {
        return new FunctionCallExpression(ctx, this);
    }

    @Override
    public StatementExpression visitFunctionDeclaration(TParser.FunctionDeclarationContext ctx) {
        return new FunctionExpression(ctx, this);
    }

    @Override
    public Expression visitLogicalOrPass(TParser.LogicalOrPassContext ctx) {
        return visit(ctx.logicalAndExpression());
    }

    @Override
    public Expression visitLogicalOrExpr(TParser.LogicalOrExprContext ctx) {
        return new BooleanExpression(
                visit(ctx.lval),
                visit(ctx.rval),
                OperatorFactory.binary(ctx.op.getType()));
    }

    @Override
    public Expression visitLogicalAndPass(TParser.LogicalAndPassContext ctx) {
        return visit(ctx.logicalNotExpression());
    }

    @Override
    public Expression visitLogicalAndExpr(TParser.LogicalAndExprContext ctx) {
        return new BooleanExpression(
                visit(ctx.lval),
                visit(ctx.rval),
                OperatorFactory.binary(ctx.op.getType()));
    }

    @Override
    public Expression visitLogicalRelationalExpr(TParser.LogicalRelationalExprContext ctx) {
        return visit(ctx.relationalExpression());
    }

    @Override
    public Expression visitLogicalNotExpr(TParser.LogicalNotExprContext ctx) {
        return new BooleanExpression(
                visit(ctx.lval),
                OperatorFactory.unary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitArithmeticExpr(TParser.ArithmeticExprContext ctx) {
        return visit(ctx.arithmeticExpression());
    }

    @Override
    public Expression visitRelationalExpr(TParser.RelationalExprContext ctx) {
        return new BooleanExpression(
                visit(ctx.lval),
                visit(ctx.rval),
                OperatorFactory.binary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitNumPowExpr(TParser.NumPowExprContext ctx) {
        return new ArithmeticExpression(
                visit(ctx.lval),
                visit(ctx.rval),
                OperatorFactory.binary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitNumUnaryExpr(TParser.NumUnaryExprContext ctx) {
        return new ArithmeticExpression(
                visit(ctx.lval),
                OperatorFactory.unary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitNumMultiplicativeExpr(@NotNull TParser.NumMultiplicativeExprContext ctx) {
        return new ArithmeticExpression(
                visit(ctx.lval),
                visit(ctx.rval),
                OperatorFactory.binary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitNumAdditiveExpr(@NotNull TParser.NumAdditiveExprContext ctx) {
        return new ArithmeticExpression(
                visit(ctx.lval),
                visit(ctx.rval),
                OperatorFactory.binary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitAbstractExpr(TParser.AbstractExprContext ctx) {
        return visit(ctx.primaryExpression());
    }


    @Override
    public Expression visitConstNumExpr(TParser.ConstNumExprContext ctx) {
        return new ConstantExpression(
                new Value(Double.valueOf(ctx.getText()))
        );
    }

    @Override
    public Expression visitConstTextExpr(TParser.ConstTextExprContext ctx) {
        String str = ctx.STRING().getText();

        return new ConstantExpression(
                new Value(str.substring(1, str.length() - 1).replace("\"\"", "\""))
        );
    }

    @Override
    public Expression visitConstBoolExpr(TParser.ConstBoolExprContext ctx) {
        return new ConstantExpression(
                new Value(Boolean.parseBoolean(ctx.getText()))
        );
    }

    @Override
    public Expression visitConstNullExpr(TParser.ConstNullExprContext ctx) {
        return new ConstantExpression(new Value(null));
    }

    @Override
    public Expression visitVariableRefExpr(TParser.VariableRefExprContext ctx) {
        return new VariableExpression(ctx.ID().getText(), this);
    }

    @Override
    public Expression visitFunctionRefExpr(TParser.FunctionRefExprContext ctx) {
        return visit(ctx.functionCall());
    }

    @Override
    public Expression visitParExpr(TParser.ParExprContext ctx) {
        return this.visit(ctx.expr());
    }

}
