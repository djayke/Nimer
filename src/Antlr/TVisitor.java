// Generated from /home/tychus/IdeaProjects/Nimer/grammar/T.g4 by ANTLR 4.13.2
package Antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link TParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface TVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link TParser#parse}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParse(TParser.ParseContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(TParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(TParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#blockStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStatement(TParser.BlockStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#declareStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclareStatement(TParser.DeclareStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentStatement(TParser.AssignmentStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(TParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#condition_block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition_block(TParser.Condition_blockContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(TParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(TParser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(TParser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#printStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStatement(TParser.PrintStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#functionCallStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCallStatement(TParser.FunctionCallStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(TParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(TParser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameters(TParser.ParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(TParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(TParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrExpression(TParser.LogicalOrExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndExpression(TParser.LogicalAndExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalNotExpression(TParser.LogicalNotExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpression(TParser.RelationalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numAdditiveExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumAdditiveExpr(TParser.NumAdditiveExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code abstractExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAbstractExpr(TParser.AbstractExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numUnaryExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumUnaryExpr(TParser.NumUnaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numMultiplicativeExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumMultiplicativeExpr(TParser.NumMultiplicativeExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numPowExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumPowExpr(TParser.NumPowExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExpr(TParser.NumExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code textExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextExpr(TParser.TextExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code booleanExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanExpr(TParser.BooleanExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code nilExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNilExpr(TParser.NilExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code funcIdExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncIdExpr(TParser.FuncIdExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code identifierExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierExpr(TParser.IdentifierExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParExpr(TParser.ParExprContext ctx);
}