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
	 * Visit a parse tree produced by {@link TParser#assignmentExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentExpression(TParser.AssignmentExpressionContext ctx);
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
	 * Visit a parse tree produced by {@link TParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(TParser.ParameterContext ctx);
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
	 * Visit a parse tree produced by the {@code logicalOrExpr}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrExpr(TParser.LogicalOrExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalOrPass}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrPass(TParser.LogicalOrPassContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalAndExpr}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndExpr(TParser.LogicalAndExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalAndPass}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndPass(TParser.LogicalAndPassContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalNotExpr}
	 * labeled alternative in {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalNotExpr(TParser.LogicalNotExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalRelationalExpr}
	 * labeled alternative in {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalRelationalExpr(TParser.LogicalRelationalExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code relationalExpr}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpr(TParser.RelationalExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arithmeticExpr}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArithmeticExpr(TParser.ArithmeticExprContext ctx);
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
	 * Visit a parse tree produced by the {@code constExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstExpr(TParser.ConstExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code refExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRefExpr(TParser.RefExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParExpr(TParser.ParExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionRefExpr}
	 * labeled alternative in {@link TParser#variableExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionRefExpr(TParser.FunctionRefExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code variableRefExpr}
	 * labeled alternative in {@link TParser#variableExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableRefExpr(TParser.VariableRefExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code constNumExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstNumExpr(TParser.ConstNumExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code constTextExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstTextExpr(TParser.ConstTextExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code constBoolExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstBoolExpr(TParser.ConstBoolExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code constNullExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstNullExpr(TParser.ConstNullExprContext ctx);
}