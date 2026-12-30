package Frontend.AST.Builder;

import Frontend.AST.Expression.*;
import Frontend.AST.Expression.AssignExpression.LitteralExpression;
import Frontend.AST.Expression.AssignExpression.VariableExpression;
import Frontend.AST.Expression.OperatorExpression.OperationExpression;
import Frontend.Antlr.TBaseVisitor;
import Frontend.Antlr.TParser;
import Runtime.Operator.Operator;
import Runtime.Value.Value;

import java.util.ArrayList;
import java.util.List;

public class ExpressionBuilder extends TBaseVisitor<Expression> {

    @Override
    public Expression visitFunctionCall(TParser.FunctionCallContext ctx) {
        String name = ctx.ID().getText();
        int error = ctx.getStart().getLine();

        List<Expression> arguments = new ArrayList<>();

        if (ctx.arguments() != null) {
            for (TParser.ExprContext argument : ctx.arguments().expr()) {
                arguments.add(visit(argument));
            }
        }

        Expression target = new VariableExpression(name, error);

        return new FunctionExpression(target, arguments, error);
    }

    @Override
    public Expression visitExpr(TParser.ExprContext ctx) {
        return visit(ctx.logicalOrExpression());
    }

    @Override
    public Expression visitLogicalOrBinary(TParser.LogicalOrBinaryContext ctx) {
        return new OperationExpression(
                visit(ctx.logicalOrExpression()),
                visit(ctx.logicalAndExpression()),
                getOperator(ctx.op.getType()),
                ctx.getStart().getLine()
        );
    }

    @Override
    public Expression visitLogicalOrBase(TParser.LogicalOrBaseContext ctx) {
        return visit(ctx.logicalAndExpression());
    }

    @Override
    public Expression visitLogicalAndBinary(TParser.LogicalAndBinaryContext ctx) {
        return new OperationExpression(
                visit(ctx.logicalAndExpression()),
                visit(ctx.logicalNotExpression()),
                getOperator(ctx.op.getType()),
                ctx.getStart().getLine()
        );
    }

    @Override
    public Expression visitLogicalAndBase(TParser.LogicalAndBaseContext ctx) {
        return visit(ctx.logicalNotExpression());
    }
    @Override
    public Expression visitLogicalNotExpression(TParser.LogicalNotExpressionContext ctx) {
        if (ctx.NOT() != null) {
            return new OperationExpression(
                    visit(ctx.logicalNotExpression()),
                    null,
                    Operator.NOT,
                    ctx.getStart().getLine()
            );
        }

        return visit(ctx.relationalExpression());
    }

    @Override
    public Expression visitRelationalBinary(TParser.RelationalBinaryContext ctx) {
        return new OperationExpression(
                visit(ctx.relationalExpression()),
                visit(ctx.additiveExpression()),
                getOperator(ctx.op.getType()),
                ctx.getStart().getLine()
        );
    }

    @Override
    public Expression visitRelationalBase(TParser.RelationalBaseContext ctx) {
        return visit(ctx.additiveExpression());
    }

    @Override
    public Expression visitAdditiveBinary(TParser.AdditiveBinaryContext ctx) {
        return new OperationExpression(
                visit(ctx.additiveExpression()),
                visit(ctx.multiplicativeExpression()),
                getOperator(ctx.op.getType()),
                ctx.getStart().getLine()
        );
    }

    @Override
    public Expression visitAdditiveBase(TParser.AdditiveBaseContext ctx) {
        return visit(ctx.multiplicativeExpression());
    }

    @Override
    public Expression visitUnaryExpression(TParser.UnaryExpressionContext ctx) {
        if (ctx.SUB() != null) {
            return new OperationExpression(
                    visit(ctx.unaryExpression()),
                    null,
                    Operator.SUB,
                    ctx.getStart().getLine()
            );
        }

        return visit(ctx.powerExpression());
    }

    @Override
    public Expression visitPowerExpression(TParser.PowerExpressionContext ctx) {
        Expression left = visit(ctx.primaryExpression());

        if (ctx.POW() == null) {
            return left;
        }

        return new OperationExpression(
                left,
                visit(ctx.unaryExpression()),
                Operator.POW,
                ctx.getStart().getLine()
        );
    }

    @Override
    public Expression visitPrimaryMethodCall(TParser.PrimaryMethodCallContext ctx) {
        Expression object = visit(ctx.primaryExpression());
        String method = ctx.ID().getText();

        List<Expression> arguments = new ArrayList<>();

        if (ctx.arguments() != null) {
            for (TParser.ExprContext argument : ctx.arguments().expr()) {
                arguments.add(visit(argument));
            }
        }

        Expression target = new OperationExpression(
                object,
                new LitteralExpression(Value.string(method)),
                Operator.MEMBER_ACCESS,
                ctx.getStart().getLine()
        );

        return new FunctionExpression(
                target,
                arguments,
                ctx.getStart().getLine()
        );
    }

    @Override
    public Expression visitPrimaryProperty(TParser.PrimaryPropertyContext ctx) {
        return new OperationExpression(
                visit(ctx.primaryExpression()),
                new LitteralExpression(Value.string(ctx.ID().getText())),
                Operator.MEMBER_ACCESS,
                ctx.getStart().getLine()
        );
    }

    @Override
    public Expression visitPrimaryVariable(TParser.PrimaryVariableContext ctx) {
        return new VariableExpression(
                ctx.ID().getText(),
                ctx.getStart().getLine()
        );
    }

    @Override
    public Expression visitPrimaryFunctionCall(TParser.PrimaryFunctionCallContext ctx) {
        return visit(ctx.functionCall());
    }

    @Override
    public Expression visitPrimaryNew(TParser.PrimaryNewContext ctx) {
        return visit(ctx.newExpression());
    }

    @Override
    public Expression visitPrimaryConstant(TParser.PrimaryConstantContext ctx) {
        return visit(ctx.constantExpr());
    }

    @Override
    public Expression visitPrimaryParenthesized(TParser.PrimaryParenthesizedContext ctx) {
        return visit(ctx.expr());
    }


    @Override
    public Expression visitConstantExpr(TParser.ConstantExprContext ctx) {
        if (ctx.INT() != null || ctx.FLOAT() != null) {
            return new LitteralExpression(
                    Value.number(Double.parseDouble(ctx.getText()))
            );
        }

        if (ctx.STRING() != null) {
            String text = ctx.getText();

            return new LitteralExpression(
                    Value.string(
                            text.substring(1, text.length() - 1)
                                    .replace("\"\"", "\"")
                    )
            );
        }

        if (ctx.TRUE() != null) {
            return new LitteralExpression(Value.bool(true));
        }

        if (ctx.FALSE() != null) {
            return new LitteralExpression(Value.bool(false));
        }

        return new LitteralExpression(Value.NULL);
    }

    @Override
    public Expression visitNewExpression(TParser.NewExpressionContext ctx) {
        List<Expression> arguments = ctx.arguments() == null
                ? List.of()
                : ctx.arguments().expr().stream()
                .map(this::visit)
                .toList();

        return new NewExpression(ctx.ID().getText(), arguments);
    }


    /**
     *
     * @param tokenType
     * @return
     */
    private Operator getOperator(int tokenType) {
        return switch (tokenType) {
            case TParser.ADD -> Operator.ADD;
            case TParser.SUB -> Operator.SUB;
            case TParser.MUL -> Operator.MUL;
            case TParser.DIV -> Operator.DIV;
            case TParser.MOD -> Operator.MOD;
            case TParser.POW -> Operator.POW;

            case TParser.LT -> Operator.LESS_THAN;
            case TParser.GT -> Operator.GREATER_THAN;
            case TParser.LTEQ -> Operator.LESS_THAN_OR_EQUAL;
            case TParser.GTEQ -> Operator.GREATER_THAN_OR_EQUAL;
            case TParser.EQ -> Operator.EQUAL;
            case TParser.NEQ -> Operator.NOT_EQUAL;

            case TParser.AND -> Operator.AND;
            case TParser.OR -> Operator.OR;

            default -> throw new IllegalArgumentException(
                    "Unknown operator token: " + tokenType
            );
        };
    }

}