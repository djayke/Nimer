// Generated from /home/jayjay14122/IdeaProjects/Nimer/grammar/T.g4 by ANTLR 4.13.2
package Frontend.Antlr;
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
	 * Visit a parse tree produced by {@link TParser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatement(TParser.ExpressionStatementContext ctx);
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
	 * Visit a parse tree produced by {@link TParser#conditionBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditionBlock(TParser.ConditionBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(TParser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(TParser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(TParser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(TParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#printStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStatement(TParser.PrintStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#scanStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScanStatement(TParser.ScanStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#breakStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStatement(TParser.BreakStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#continueStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStatement(TParser.ContinueStatementContext ctx);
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
	 * Visit a parse tree produced by the {@code LogicalOrBase}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrBase(TParser.LogicalOrBaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalOrBinary}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrBinary(TParser.LogicalOrBinaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalAndBase}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndBase(TParser.LogicalAndBaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalAndBinary}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndBinary(TParser.LogicalAndBinaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalNotExpression(TParser.LogicalNotExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RelationalBinary}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalBinary(TParser.RelationalBinaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RelationalBase}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalBase(TParser.RelationalBaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AdditiveBinary}
	 * labeled alternative in {@link TParser#additiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveBinary(TParser.AdditiveBinaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AdditiveBase}
	 * labeled alternative in {@link TParser#additiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveBase(TParser.AdditiveBaseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MultiplicativeBinary}
	 * labeled alternative in {@link TParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicativeBinary(TParser.MultiplicativeBinaryContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MultiplicativeBase}
	 * labeled alternative in {@link TParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicativeBase(TParser.MultiplicativeBaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#unaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpression(TParser.UnaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#powerExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPowerExpression(TParser.PowerExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpression(TParser.PrimaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(TParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstantExpr(TParser.ConstantExprContext ctx);
}