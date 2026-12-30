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
	 * Visit a parse tree produced by {@link TParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(TParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableAssignment}
	 * labeled alternative in {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableAssignment(TParser.VariableAssignmentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyAssignment}
	 * labeled alternative in {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyAssignment(TParser.PropertyAssignmentContext ctx);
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
	 * Visit a parse tree produced by {@link TParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(TParser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassMember(TParser.ClassMemberContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDeclaration(TParser.ConstructorDeclarationContext ctx);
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
	 * Visit a parse tree produced by the {@code PrimaryMethodCall}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryMethodCall(TParser.PrimaryMethodCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrimaryProperty}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryProperty(TParser.PrimaryPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrimaryFunctionCall}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryFunctionCall(TParser.PrimaryFunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrimaryVariable}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryVariable(TParser.PrimaryVariableContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrimaryNew}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryNew(TParser.PrimaryNewContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrimaryConstant}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryConstant(TParser.PrimaryConstantContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrimaryParenthesized}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryParenthesized(TParser.PrimaryParenthesizedContext ctx);
	/**
	 * Visit a parse tree produced by {@link TParser#newExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewExpression(TParser.NewExpressionContext ctx);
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