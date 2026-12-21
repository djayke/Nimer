package AST;

import AST.Expression.*;
import AST.Expression.Statement.MemoryAccessStatement.PrintExpression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.TypeExpression.Type.Primitif.ConstantExpression;
import AST.Expression.TypeExpression.Type.Primitif.VariableExpression;
import AST.Expression.TypeExpression.Type.Primitif.ArithmeticExpression;
import AST.Expression.TypeExpression.Type.Primitif.BooleanExpression;
import AST.Factory.OperatorFactory;
import AST.Factory.StatementFactory;
import AST.Expression.Statement.FunctionStatement.BlockExpression;
import AST.Expression.Statement.BranchStatement.ForExpression;
import AST.Expression.Statement.FunctionStatement.ReturnExpression;
import AST.Expression.Statement.BranchStatement.IfExpression;
import AST.Expression.Statement.BranchStatement.WhileExpression;
import AST.Expression.Statement.MemoryAccessStatement.AssignementExpression;
import AST.SymbolTable.TableSymbol;
import Antlr.TBaseVisitor;
import Antlr.TParser;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.ArrayList;
import java.util.List;

import static AST.Factory.OperatorFactory.binary;

public class AbstractSyntaxTree extends TBaseVisitor<Expression> {

    // store variables (there's only one global scope!)
    public TableSymbol table = new TableSymbol();



    @Override
    public Expression visitParse(TParser.ParseContext ctx) {
        return visit(ctx.block());
    }

    @Override
    public Expression visitBlock(TParser.BlockContext ctx) {
        return StatementFactory.createBlock(ctx, this);
    }


    @Override
    public Expression visitBlockStatement(TParser.BlockStatementContext ctx) {
        return visit(ctx.block());
    }

    @Override
    public Expression visitAssignmentExpression(TParser.AssignmentExpressionContext ctx) {
        return StatementFactory.createAssignment(
                ctx.ID().getText(),
                visit(ctx.expr())
        );
    }

    @Override
    public Expression visitAssignmentStatement(TParser.AssignmentStatementContext ctx) {
        String identifier = ctx.assignmentExpression().ID().getText(); // identifier value
        Expression expr = visit(ctx.assignmentExpression().expr()); // expression value
        return new AssignementExpression(identifier,expr);
    }

    @Override
    public Expression visitDeclareStatement(TParser.DeclareStatementContext ctx) {
        if (ctx.ID() != null) {
            return StatementFactory.createDeclaration(
                    ctx.ID().getText(),
                    null
            );
        }

        return StatementFactory.createDeclaration(
                ctx.assignmentStatement().assignmentExpression().ID().getText(),
                visit(ctx.assignmentStatement().assignmentExpression())
        );

    }

    // if override
    @Override
    public Expression visitIfStatement(TParser.IfStatementContext ctx) {
        List<Expression> conditions = new ArrayList<>();
        List<Expression> blocks = new ArrayList<>();

        for (TParser.Condition_blockContext condition : ctx.condition_block()) {
            conditions.add(visit(condition.expr()));
            blocks.add(((Expression)visit(condition.blockStatement())));
        }

        Expression elseBlock = ctx.blockStatement() != null
                ? (Expression) visit(ctx.blockStatement())
                : null;

        return new IfExpression(conditions, blocks, elseBlock);
    }

    // while override
    @Override
    public Expression visitWhileStatement(TParser.WhileStatementContext ctx) {
        Expression condition = visit(ctx.expr());
        BlockExpression block = (BlockExpression) visit(ctx.blockStatement());
        return new WhileExpression(condition, block);
    }

    @Override
    public Expression visitForStatement(TParser.ForStatementContext ctx) {
        Expression initialization = (Expression) visit(ctx.assignmentExpression(0));
        Expression condition = visit(ctx.expr());
        Expression increment = (Expression) visit(ctx.assignmentExpression(1));
        BlockExpression block = (BlockExpression) visit(ctx.blockStatement());

        return new ForExpression(
                condition,
                block,
                initialization,
                increment
        );
    }

    @Override
    public ReturnExpression visitReturnStatement(TParser.ReturnStatementContext ctx) {
        Expression returnExpression = visit(ctx.expr());
        return new ReturnExpression(returnExpression);
    }

    @Override
    public Expression visitPrintStatement(TParser.PrintStatementContext ctx) {
        Expression returnExpression = visit(ctx.expr());
        return new PrintExpression(returnExpression);
    }

    @Override
    public Expression visitVariableRefExpr(TParser.VariableRefExprContext ctx) {
        return new VariableExpression(ctx.ID().getText());
    }

    @Override
    public Expression visitFunctionRefExpr(TParser.FunctionRefExprContext ctx) {
        return visit(ctx.functionCall());   //ctx.functionCall().arguments().expr().forEach();
    }

    @Override
    public Expression visitFunctionCallStatement(TParser.FunctionCallStatementContext ctx) {
        return visit(ctx.functionCall());
    }

    @Override
    public Expression visitFunctionCall(TParser.FunctionCallContext ctx) {
        return StatementFactory.createFunctionCall(ctx,this);
    }

    @Override
    public Expression visitFunctionDeclaration(TParser.FunctionDeclarationContext ctx) {
        return StatementFactory.createFunctionDeclaration(ctx,this);
    }

    @Override
    public Expression visitLogicalOrPass(TParser.LogicalOrPassContext ctx) {
        return visit(ctx.logicalAndExpression());
    }

    @Override
    public Expression visitLogicalOrExpr(TParser.LogicalOrExprContext ctx) {
        return OperatorFactory.createBinary(
                visit(ctx.lval),
                visit(ctx.rval),
                BinaryOperator.OR
        );
    }

    @Override
    public Expression visitLogicalAndPass(TParser.LogicalAndPassContext ctx) {
        return visit(ctx.logicalNotExpression());
    }

    @Override
    public Expression visitLogicalAndExpr(TParser.LogicalAndExprContext ctx) {
        return OperatorFactory.createBinary(
                visit(ctx.lval),
                visit(ctx.rval),
                BinaryOperator.AND
        );
    }

    @Override
    public Expression visitLogicalRelationalExpr(TParser.LogicalRelationalExprContext ctx) {
        return visit(ctx.relationalExpression());
    }

    @Override
    public Expression visitLogicalNotExpr(TParser.LogicalNotExprContext ctx) {
        return new BooleanExpression(
                visit(ctx.lval),
                UnaryOperator.NOT
        );
    }

    @Override
    public Expression visitArithmeticExpr(TParser.ArithmeticExprContext ctx) {
        return visit(ctx.arithmeticExpression());
    }

    @Override
    public Expression visitRelationalExpr(TParser.RelationalExprContext ctx) {
        return OperatorFactory.createBinary(
                visit(ctx.lval),
                visit(ctx.rval),
                binary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitNumPowExpr(TParser.NumPowExprContext ctx) {
        return OperatorFactory.createBinary(
                visit(ctx.lval),
                visit(ctx.rval),
                binary(ctx.op.getType())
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
        return OperatorFactory.createBinary(
                visit(ctx.lval),
                visit(ctx.rval),
                binary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitNumAdditiveExpr(@NotNull TParser.NumAdditiveExprContext ctx) {
        return OperatorFactory.createBinary(
                visit(ctx.lval),
                visit(ctx.rval),
                binary(ctx.op.getType())
        );
    }

    @Override
    public Expression visitAbstractExpr(TParser.AbstractExprContext ctx) {
        return visit(ctx.primaryExpression());
    }

    @Override
    public Expression visitConstNumExpr(TParser.ConstNumExprContext ctx) {
        return new ConstantExpression(
                Value.number(Double.parseDouble(ctx.getText()))
        );
    }

    @Override
    public Expression visitConstTextExpr(TParser.ConstTextExprContext ctx) {
        String str = ctx.STRING().getText();

        return new ConstantExpression(
                Value.string(str.substring(1, str.length() - 1).replace("\"\"", "\""))
        );
    }

    @Override
    public Expression visitConstBoolExpr(TParser.ConstBoolExprContext ctx) {
        return new ConstantExpression(
                Value.bool(Boolean.parseBoolean(ctx.getText()))
        );
    }

    @Override
    public Expression visitConstNullExpr(TParser.ConstNullExprContext ctx) {
        return new ConstantExpression(Value.NULL);
    }


    @Override
    public Expression visitParExpr(TParser.ParExprContext ctx) {
        return this.visit(ctx.expr());
    }

}
