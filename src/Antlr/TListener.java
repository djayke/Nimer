// Generated from /home/tychus/IdeaProjects/Nimer/grammar/T.g4 by ANTLR 4.13.2
package Antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link TParser}.
 */
public interface TListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link TParser#parse}.
	 * @param ctx the parse tree
	 */
	void enterParse(TParser.ParseContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#parse}.
	 * @param ctx the parse tree
	 */
	void exitParse(TParser.ParseContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(TParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(TParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(TParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(TParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#blockStatement}.
	 * @param ctx the parse tree
	 */
	void enterBlockStatement(TParser.BlockStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#blockStatement}.
	 * @param ctx the parse tree
	 */
	void exitBlockStatement(TParser.BlockStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#declareStatement}.
	 * @param ctx the parse tree
	 */
	void enterDeclareStatement(TParser.DeclareStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#declareStatement}.
	 * @param ctx the parse tree
	 */
	void exitDeclareStatement(TParser.DeclareStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentStatement(TParser.AssignmentStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentStatement(TParser.AssignmentStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#assignmentExpression}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentExpression(TParser.AssignmentExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#assignmentExpression}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentExpression(TParser.AssignmentExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(TParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(TParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#condition_block}.
	 * @param ctx the parse tree
	 */
	void enterCondition_block(TParser.Condition_blockContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#condition_block}.
	 * @param ctx the parse tree
	 */
	void exitCondition_block(TParser.Condition_blockContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(TParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(TParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(TParser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(TParser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(TParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(TParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void enterPrintStatement(TParser.PrintStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void exitPrintStatement(TParser.PrintStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#functionCallStatement}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCallStatement(TParser.FunctionCallStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#functionCallStatement}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCallStatement(TParser.FunctionCallStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(TParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(TParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(TParser.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(TParser.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#parameters}.
	 * @param ctx the parse tree
	 */
	void enterParameters(TParser.ParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#parameters}.
	 * @param ctx the parse tree
	 */
	void exitParameters(TParser.ParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(TParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(TParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(TParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(TParser.ArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(TParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(TParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalOrExpr}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOrExpr(TParser.LogicalOrExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalOrExpr}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOrExpr(TParser.LogicalOrExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalOrPass}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOrPass(TParser.LogicalOrPassContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalOrPass}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOrPass(TParser.LogicalOrPassContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalAndExpr}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAndExpr(TParser.LogicalAndExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalAndExpr}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAndExpr(TParser.LogicalAndExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalAndPass}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAndPass(TParser.LogicalAndPassContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalAndPass}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAndPass(TParser.LogicalAndPassContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalNotExpr}
	 * labeled alternative in {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalNotExpr(TParser.LogicalNotExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalNotExpr}
	 * labeled alternative in {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalNotExpr(TParser.LogicalNotExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalRelationalExpr}
	 * labeled alternative in {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalRelationalExpr(TParser.LogicalRelationalExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalRelationalExpr}
	 * labeled alternative in {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalRelationalExpr(TParser.LogicalRelationalExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code relationalExpr}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void enterRelationalExpr(TParser.RelationalExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code relationalExpr}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void exitRelationalExpr(TParser.RelationalExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code arithmeticExpr}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void enterArithmeticExpr(TParser.ArithmeticExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code arithmeticExpr}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void exitArithmeticExpr(TParser.ArithmeticExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numAdditiveExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void enterNumAdditiveExpr(TParser.NumAdditiveExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numAdditiveExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void exitNumAdditiveExpr(TParser.NumAdditiveExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code abstractExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void enterAbstractExpr(TParser.AbstractExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code abstractExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void exitAbstractExpr(TParser.AbstractExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numUnaryExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void enterNumUnaryExpr(TParser.NumUnaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numUnaryExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void exitNumUnaryExpr(TParser.NumUnaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numMultiplicativeExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void enterNumMultiplicativeExpr(TParser.NumMultiplicativeExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numMultiplicativeExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void exitNumMultiplicativeExpr(TParser.NumMultiplicativeExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numPowExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void enterNumPowExpr(TParser.NumPowExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numPowExpr}
	 * labeled alternative in {@link TParser#arithmeticExpression}.
	 * @param ctx the parse tree
	 */
	void exitNumPowExpr(TParser.NumPowExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterConstExpr(TParser.ConstExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitConstExpr(TParser.ConstExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code refExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterRefExpr(TParser.RefExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code refExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitRefExpr(TParser.RefExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterParExpr(TParser.ParExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parExpr}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitParExpr(TParser.ParExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionRefExpr}
	 * labeled alternative in {@link TParser#variableExpr}.
	 * @param ctx the parse tree
	 */
	void enterFunctionRefExpr(TParser.FunctionRefExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionRefExpr}
	 * labeled alternative in {@link TParser#variableExpr}.
	 * @param ctx the parse tree
	 */
	void exitFunctionRefExpr(TParser.FunctionRefExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variableRefExpr}
	 * labeled alternative in {@link TParser#variableExpr}.
	 * @param ctx the parse tree
	 */
	void enterVariableRefExpr(TParser.VariableRefExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variableRefExpr}
	 * labeled alternative in {@link TParser#variableExpr}.
	 * @param ctx the parse tree
	 */
	void exitVariableRefExpr(TParser.VariableRefExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constNumExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void enterConstNumExpr(TParser.ConstNumExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constNumExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void exitConstNumExpr(TParser.ConstNumExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constTextExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void enterConstTextExpr(TParser.ConstTextExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constTextExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void exitConstTextExpr(TParser.ConstTextExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constBoolExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void enterConstBoolExpr(TParser.ConstBoolExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constBoolExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void exitConstBoolExpr(TParser.ConstBoolExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code constNullExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void enterConstNullExpr(TParser.ConstNullExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code constNullExpr}
	 * labeled alternative in {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void exitConstNullExpr(TParser.ConstNullExprContext ctx);
}