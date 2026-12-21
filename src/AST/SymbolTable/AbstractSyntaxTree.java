package AST.SymbolTable;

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

        return switch (ctx.type.getType()) {
            case TParser.NUM -> new DeclarationExpression(identifier, Type.NUM, this);
            case TParser.BOOL -> new DeclarationExpression(identifier, Type.BOOL, this);
            case TParser.TEXT -> new DeclarationExpression(identifier, Type.TEXT, this);
            default -> throw new IllegalArgumentException("Unknown type");
        };
    }

    // if override
    @Override
    public StatementExpression visitIfStatement(TParser.IfStatementContext ctx) {
        List<Expression> conditions = new ArrayList<>();
        List<Expression> blocks = new ArrayList<>();

        for (TParser.Condition_blockContext condition : ctx.condition_block()) {
            conditions.add(visit(condition.expr()));
            blocks.add(visit(condition.blockStatement()));
        }

        Expression elseBlock = ctx.blockStatement() != null
                ? visit(ctx.blockStatement())
                : null;

        return new IfExpression(conditions, blocks, elseBlock);
    }

    // while override
    @Override
    public StatementExpression visitWhileStatement(TParser.WhileStatementContext ctx) {
        Expression condition = visit(ctx.expr());
        Expression block = visit(ctx.blockStatement());

        return new WhileExpression(condition, block);
    }

    @Override
    public StatementExpression visitForStatement(TParser.ForStatementContext ctx) {

        Expression initialization = visit(ctx.assignmentStatement(0));
        Expression condition = visit(ctx.expr());
        Expression increment = visit(ctx.assignmentStatement(1));
        Expression block = visit(ctx.blockStatement());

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
        return new FunctionDeclarationExpression(ctx, this);
    }

    @Override
    public Expression visitLogicalOrPass(TParser.LogicalOrPassContext ctx) {
        return visit(ctx.logicalAndExpression());
    }

    @Override
    public Expression visitLogicalOrExpr(TParser.LogicalOrExprContext ctx) {
        Expression left = visit(ctx.lval);
        Expression right = visit(ctx.rval);
        return new BooleanExpression(left, right, BinaryOperator.OR);
    }

    @Override
    public Expression visitLogicalAndPass(TParser.LogicalAndPassContext ctx) {
        return visit(ctx.logicalNotExpression());
    }

    @Override
    public Expression visitLogicalAndExpr(TParser.LogicalAndExprContext ctx) {
        Expression left = visit(ctx.lval);
        Expression right = visit(ctx.rval);
        return new BooleanExpression(left, right, BinaryOperator.AND);
    }

    @Override
    public Expression visitLogicalRelationalExpr(TParser.LogicalRelationalExprContext ctx) {
        return visit(ctx.relationalExpression());
    }

    @Override
    public Expression visitLogicalNotExpr(TParser.LogicalNotExprContext ctx) {
        Expression operand = visit(ctx.lval);
        return new BooleanExpression(operand, UnaryOperator.NOT);
    }

    @Override
    public Expression visitArithmeticExpr(TParser.ArithmeticExprContext ctx) {
        return visit(ctx.arithmeticExpression());
    }

    @Override
    public Expression visitRelationalExpr(TParser.RelationalExprContext ctx) {
        Expression left = visit(ctx.lval);
        Expression right = visit(ctx.rval);

        BinaryOperator operator = switch (ctx.op.getType()){
            case TParser.LT -> BinaryOperator.LESS_THAN;
            case TParser.LTEQ -> BinaryOperator.LESS_THAN_OR_EQUAL;
            case TParser.GT -> BinaryOperator.GREATER_THAN;
            case TParser.GTEQ -> BinaryOperator.GREATER_THAN_OR_EQUAL;
            case TParser.EQ -> BinaryOperator.EQUAL;
            case TParser.NEQ -> BinaryOperator.NOT_EQUAL;
            default -> throw new IllegalArgumentException("Unknow Operator");
        };

        return new BooleanExpression(left, right, operator);
    }

    @Override
    public Expression visitNumPowExpr(TParser.NumPowExprContext ctx) {
        Expression left = visit(ctx.lval);
        Expression right = visit(ctx.rval);

        BinaryOperator operator = switch (ctx.op.getType()){
            case TParser.POW -> BinaryOperator.POW;
            default -> throw new IllegalArgumentException("Unknow Operator");
        };

        return new ArithmeticExpression(left, right, operator);
    }

    @Override
    public Expression visitNumUnaryExpr(TParser.NumUnaryExprContext ctx) {
        Expression operand = visit(ctx.lval);

        UnaryOperator operator = switch (ctx.op.getType()){
            case TParser.SUB -> UnaryOperator.NEGATIVE;
            default -> throw new IllegalArgumentException("Unknow Operator");
        };

        return new ArithmeticExpression(operand, operator);
    }

    @Override
    public Expression visitNumMultiplicativeExpr(@NotNull TParser.NumMultiplicativeExprContext ctx) {
        Expression left = visit(ctx.lval);
        Expression right = visit(ctx.rval);

        BinaryOperator operator = switch (ctx.op.getType()){
            case TParser.MUL -> BinaryOperator.MUL;
            case TParser.DIV -> BinaryOperator.DIV;
            case TParser.MOD -> BinaryOperator.MOD;
            default -> throw new IllegalArgumentException("Unknow Operator");
        };

        return new ArithmeticExpression(left, right, operator);
    }

    @Override
    public Expression visitNumAdditiveExpr(@NotNull TParser.NumAdditiveExprContext ctx) {
        Expression left = visit(ctx.lval);
        Expression right = visit(ctx.rval);

        BinaryOperator operator = switch (ctx.op.getType()){
            case TParser.ADD -> BinaryOperator.ADD;
            case TParser.SUB -> BinaryOperator.SUB;
            default -> throw new IllegalArgumentException("Unknow Operator");
        };

        return new ArithmeticExpression(left, right, operator);
    }

    @Override
    public Expression visitAbstractExpr(TParser.AbstractExprContext ctx) {
        return visit(ctx.primaryExpression());
    }

    @Override
    public Expression visitNumExpr(TParser.NumExprContext ctx) {
        return new ConstantExpression(
                new Value(Double.valueOf(ctx.getText()))
        );
    }

    @Override
    public Expression visitTextPrimaryExpr(TParser.TextPrimaryExprContext ctx) {
        String str = ctx.STRING().getText();

        return new ConstantExpression(
                new Value(str.substring(1, str.length() - 1).replace("\"\"", "\""))
        );
    }


    @Override
    public Expression visitBooleanExpr(TParser.BooleanExprContext ctx) {
        return new ConstantExpression(
                new Value(Boolean.parseBoolean(ctx.getText()))
        );
    }


    @Override
    public Expression visitNilExpr(TParser.NilExprContext ctx) {
        return new ConstantExpression(new Value(null));
    }


    @Override
    public Expression visitIdentifierExpr(TParser.IdentifierExprContext ctx) {
        return new VariableExpression(ctx.ID().getText(), this);
    }


    @Override
    public Expression visitFuncIdExpr(TParser.FuncIdExprContext ctx) {
        return visit(ctx.functionCall());
    }

    // expr overrides
    @Override
    public Expression visitParExpr(TParser.ParExprContext ctx) {
        return this.visit(ctx.expr());
    }


}
