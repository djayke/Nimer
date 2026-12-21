package AST.Factory;

import AST.AbstractSyntaxTree;
import AST.Expression.Expression;
import AST.Expression.TypeExpression.Type.Function.FunctionExpression;
import AST.Expression.Statement.FunctionStatement.BlockExpression;
import AST.Expression.Statement.BranchStatement.ForExpression;
import AST.Expression.Statement.FunctionStatement.FunctionCallExpression;
import AST.Expression.Statement.FunctionStatement.ReturnExpression;
import AST.Expression.Statement.BranchStatement.IfExpression;
import AST.Expression.Statement.BranchStatement.WhileExpression;
import AST.Expression.Statement.MemoryAccessStatement.AssignementExpression;
import AST.Expression.Statement.MemoryAccessStatement.DeclarationExpression;
import AST.Expression.Statement.MemoryAccessStatement.PrintExpression;
import Antlr.TParser;

import java.util.ArrayList;
import java.util.List;

public final class StatementFactory {

    private StatementFactory() {}

    public static IfExpression createIf(
            List<Expression> conditions,
            List<Expression> blocks,
            Expression elseBlock) {

        return new IfExpression(conditions, blocks, elseBlock);
    }

    public static WhileExpression createWhile(
            Expression condition,
            BlockExpression block) {

        return new WhileExpression(condition, block);
    }

    public static ForExpression createFor(
            Expression condition,
            BlockExpression block,
            Expression initialization,
            Expression increment) {

        return new ForExpression(condition, block, initialization, increment);
    }

    public static ReturnExpression createReturn(Expression expression) {
        return new ReturnExpression(expression);
    }

    public static PrintExpression createPrint(Expression expression) {
        return new PrintExpression(expression);
    }

    public static FunctionCallExpression createFunctionCall(TParser.FunctionCallContext ctx, AbstractSyntaxTree ast) {
            String id = ctx.ID().getText();
            List<Expression> arguments = new ArrayList<>();
            if (ctx.arguments() != null) {
                for (var expr : ctx.arguments().expr()) {
                    arguments.add(ast.visit(expr));
                }
            }

        return new FunctionCallExpression(id, arguments);
    }

    public static FunctionExpression createFunctionDeclaration(
            TParser.FunctionDeclarationContext ctx,
            AbstractSyntaxTree visitor) {

        return new FunctionExpression(ctx, visitor);
    }

    public static Expression createDeclaration(String id, Expression initializer) {
        return new DeclarationExpression(id, (AssignementExpression) initializer);
    }

    public static Expression createAssignment(String text, Expression visit) {
        return new AssignementExpression(text,visit);
    }

    public static Expression createBlock(TParser.BlockContext ctx, AbstractSyntaxTree caller) {
        List<Expression> statementExpression = new ArrayList<>();

        for (TParser.StatementContext statement : ctx.statement()) {
            Expression expression = caller.visit(statement);
            if (expression != null)
                statementExpression.add(expression);
        }

        return new BlockExpression(statementExpression);
    }
}