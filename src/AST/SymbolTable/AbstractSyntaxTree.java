package AST.SymbolTable;

import AST.Expression.*;
import AST.Expression.ControlFlowExpression.ForExpression;
import AST.Expression.ControlFlowExpression.IfExpression;
import AST.Expression.ControlFlowExpression.WhileExpression;
import AST.Expression.FunctionExpression.FunctionCallExpression;
import AST.Expression.FunctionExpression.FunctionExpression;
import AST.Expression.FunctionExpression.ReturnExpression;
import AST.Expression.MemoryAllocationExpression.AssignementExpression;
import AST.Expression.MemoryAllocationExpression.DeclarationExpression;
import AST.Expression.MemoryAllocationExpression.IdentifierExpression;
import AST.Expression.TypeExpression.Operation.Binary.BinaryOperator;
import AST.Expression.TypeExpression.Operation.Unary.UnaryOperator;
import AST.Expression.TypeExpression.Type.ArithmeticExpression;
import AST.Expression.TypeExpression.Type.BooleanExpression;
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
    public Expression visitBlock(TParser.BlockContext ctx) {
        List<Expression> expressions = new ArrayList<>();

        for (TParser.StatementContext statement : ctx.statement()) {
            Expression expression = visit(statement);
            expressions.add(expression);
        }

        return new BlockExpression(expressions);
    }

//    @Override
//    public Expression visitStatement(TParser.StatementContext ctx) {
//        return null;
//    }

    @Override
    public Expression visitBlockStatement(TParser.BlockStatementContext ctx) {
        return visit(ctx.block());
    }

    @Override
    public Expression visitAssignmentStatement(TParser.AssignmentStatementContext ctx) {
        Expression expression = visit(ctx.expr());
        return new AssignementExpression(ctx.ID().getText(), expression, this);
    }


    @Override
    public Expression visitDeclareStatement(TParser.DeclareStatementContext ctx) {
        return new DeclarationExpression(ctx.ID().getText(),this);
    }

    // if override
    @Override
    public Expression visitIfStatement(TParser.IfStatementContext ctx) {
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
    public Expression visitWhileStatement(TParser.WhileStatementContext ctx) {
        Expression condition = visit(ctx.expr());
        Expression block = visit(ctx.blockStatement());

        return new WhileExpression(condition, block);
    }

    @Override
    public Expression visitForStatement(TParser.ForStatementContext ctx) {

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
//    @Override
//    public Expression visitCondition_block(TParser.Condition_blockContext ctx) {
//        return null;
//    }

    @Override
    public Expression visitReturnStatement(TParser.ReturnStatementContext ctx) {
        Expression expression = visit(ctx.expr());
        return new ReturnExpression(expression);
    }

    @Override
    public Expression visitPrintStatement(TParser.PrintStatementContext ctx) {
        Expression expression = visit(ctx.expr());
        return new PrintExpression(expression);
    }

    @Override
    public Expression visitFunctionCallStatement(TParser.FunctionCallStatementContext ctx) {

        return new FunctionCallExpression(ctx, this);
    }
//
//    @Override
//    public Expression visitFunctionCall(TParser.FunctionCallContext ctx) {
//        return null;
//    }

    @Override
    public Expression visitFunctionDeclaration(TParser.FunctionDeclarationContext ctx) {
        return new FunctionExpression(ctx, this);
    }
//
//    @Override
//    public Expression visitParameters(TParser.ParametersContext ctx) {
//        return null;
//    }
//
//    @Override
//    public Expression visitArguments(TParser.ArgumentsContext ctx) {
//        return null;
//    }

//    @Override
//    public Expression visitExpr(TParser.ExprContext ctx) {
//        return null;
//    }

    @Override
    public Expression visitLogicalOrExpression(TParser.LogicalOrExpressionContext ctx) {
        Expression left = visit(ctx.lval);
        Expression right = visit(ctx.rval);

        BinaryOperator operator = switch (ctx.op.getType()){
            case TParser.OR -> BinaryOperator.OR;
            default -> throw new IllegalArgumentException("Unknow Operator");
        };

        return new BooleanExpression(left, right, operator);
    }

    @Override
    public Expression visitLogicalAndExpression(TParser.LogicalAndExpressionContext ctx) {
        Expression left = visit(ctx.lval);
        Expression right = visit(ctx.rval);

        BinaryOperator operator = switch (ctx.op.getType()){
            case TParser.AND -> BinaryOperator.AND;
            default -> throw new IllegalArgumentException("Unknow Operator");
        };

        return new BooleanExpression(left, right, operator);
    }

    @Override
    public Expression visitLogicalNotExpression(TParser.LogicalNotExpressionContext ctx) {
        Expression operand = visit(ctx.lval);

        UnaryOperator operator = switch (ctx.op.getType()){
            case TParser.NOT -> UnaryOperator.NOT;
            default -> throw new IllegalArgumentException("Unknow Operator");
        };

        return new BooleanExpression(operand, operator);
    }

    @Override
    public Expression visitRelationalExpression(TParser.RelationalExpressionContext ctx) {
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
    public Expression visitNumExpr(TParser.NumExprContext ctx) {
        return new LitteralExpression(new Value(Double.valueOf(ctx.getText())));
    }

    @Override
    public Expression visitTextExpr(TParser.TextExprContext ctx) {
        String str = ctx.getText();

        return new LitteralExpression(
                new Value(str.substring(1, str.length() - 1).replace("\"\"", "\""))
        );
    }


    @Override
    public Expression visitBooleanExpr(TParser.BooleanExprContext ctx) {
        return new LitteralExpression(new Value(Boolean.valueOf(ctx.getText())));
    }


    @Override
    public Expression visitNilExpr(TParser.NilExprContext ctx) {
        return new LitteralExpression(new Value(null));
    }


    @Override
    public Expression visitIdentifierExpr(TParser.IdentifierExprContext ctx) {
        return new IdentifierExpression(ctx.getText(), this);
    }


    @Override
    public Expression visitFuncIdExpr(TParser.FuncIdExprContext ctx) {
        return visit(ctx.functionCall());
    }

//    @Override
//    public Expression visit(ParseTree parseTree) {
//        return null;
//    }

    // expr overrides
    @Override
    public Expression visitParExpr(TParser.ParExprContext ctx) {
        return this.visit(ctx.expr());
    }


}
