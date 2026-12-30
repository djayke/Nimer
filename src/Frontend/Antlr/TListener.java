// Generated from /home/jayjay14122/IdeaProjects/Nimer/grammar/T.g4 by ANTLR 4.13.2
package Frontend.Antlr;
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
	 * Enter a parse tree produced by {@link TParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatement(TParser.ExpressionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatement(TParser.ExpressionStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(TParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(TParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableAssignment}
	 * labeled alternative in {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void enterVariableAssignment(TParser.VariableAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableAssignment}
	 * labeled alternative in {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void exitVariableAssignment(TParser.VariableAssignmentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropertyAssignment}
	 * labeled alternative in {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void enterPropertyAssignment(TParser.PropertyAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyAssignment}
	 * labeled alternative in {@link TParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void exitPropertyAssignment(TParser.PropertyAssignmentContext ctx);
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
	 * Enter a parse tree produced by {@link TParser#conditionBlock}.
	 * @param ctx the parse tree
	 */
	void enterConditionBlock(TParser.ConditionBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#conditionBlock}.
	 * @param ctx the parse tree
	 */
	void exitConditionBlock(TParser.ConditionBlockContext ctx);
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
	 * Enter a parse tree produced by {@link TParser#scanStatement}.
	 * @param ctx the parse tree
	 */
	void enterScanStatement(TParser.ScanStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#scanStatement}.
	 * @param ctx the parse tree
	 */
	void exitScanStatement(TParser.ScanStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStatement(TParser.BreakStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStatement(TParser.BreakStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStatement(TParser.ContinueStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStatement(TParser.ContinueStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(TParser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(TParser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterClassMember(TParser.ClassMemberContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitClassMember(TParser.ClassMemberContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDeclaration(TParser.ConstructorDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDeclaration(TParser.ConstructorDeclarationContext ctx);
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
	 * Enter a parse tree produced by the {@code LogicalOrBase}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOrBase(TParser.LogicalOrBaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalOrBase}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOrBase(TParser.LogicalOrBaseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicalOrBinary}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOrBinary(TParser.LogicalOrBinaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalOrBinary}
	 * labeled alternative in {@link TParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOrBinary(TParser.LogicalOrBinaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicalAndBase}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAndBase(TParser.LogicalAndBaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalAndBase}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAndBase(TParser.LogicalAndBaseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicalAndBinary}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAndBinary(TParser.LogicalAndBinaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalAndBinary}
	 * labeled alternative in {@link TParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAndBinary(TParser.LogicalAndBinaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalNotExpression(TParser.LogicalNotExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#logicalNotExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalNotExpression(TParser.LogicalNotExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RelationalBinary}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void enterRelationalBinary(TParser.RelationalBinaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RelationalBinary}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void exitRelationalBinary(TParser.RelationalBinaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RelationalBase}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void enterRelationalBase(TParser.RelationalBaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RelationalBase}
	 * labeled alternative in {@link TParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void exitRelationalBase(TParser.RelationalBaseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AdditiveBinary}
	 * labeled alternative in {@link TParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void enterAdditiveBinary(TParser.AdditiveBinaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AdditiveBinary}
	 * labeled alternative in {@link TParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void exitAdditiveBinary(TParser.AdditiveBinaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AdditiveBase}
	 * labeled alternative in {@link TParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void enterAdditiveBase(TParser.AdditiveBaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AdditiveBase}
	 * labeled alternative in {@link TParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void exitAdditiveBase(TParser.AdditiveBaseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MultiplicativeBinary}
	 * labeled alternative in {@link TParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicativeBinary(TParser.MultiplicativeBinaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MultiplicativeBinary}
	 * labeled alternative in {@link TParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicativeBinary(TParser.MultiplicativeBinaryContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MultiplicativeBase}
	 * labeled alternative in {@link TParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicativeBase(TParser.MultiplicativeBaseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MultiplicativeBase}
	 * labeled alternative in {@link TParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicativeBase(TParser.MultiplicativeBaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#unaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryExpression(TParser.UnaryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#unaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryExpression(TParser.UnaryExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#powerExpression}.
	 * @param ctx the parse tree
	 */
	void enterPowerExpression(TParser.PowerExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#powerExpression}.
	 * @param ctx the parse tree
	 */
	void exitPowerExpression(TParser.PowerExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryMethodCall}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryMethodCall(TParser.PrimaryMethodCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryMethodCall}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryMethodCall(TParser.PrimaryMethodCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryProperty}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryProperty(TParser.PrimaryPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryProperty}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryProperty(TParser.PrimaryPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryFunctionCall}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryFunctionCall(TParser.PrimaryFunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryFunctionCall}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryFunctionCall(TParser.PrimaryFunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryVariable}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryVariable(TParser.PrimaryVariableContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryVariable}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryVariable(TParser.PrimaryVariableContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryNew}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryNew(TParser.PrimaryNewContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryNew}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryNew(TParser.PrimaryNewContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryConstant}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryConstant(TParser.PrimaryConstantContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryConstant}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryConstant(TParser.PrimaryConstantContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryParenthesized}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryParenthesized(TParser.PrimaryParenthesizedContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryParenthesized}
	 * labeled alternative in {@link TParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryParenthesized(TParser.PrimaryParenthesizedContext ctx);
	/**
	 * Enter a parse tree produced by {@link TParser#newExpression}.
	 * @param ctx the parse tree
	 */
	void enterNewExpression(TParser.NewExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#newExpression}.
	 * @param ctx the parse tree
	 */
	void exitNewExpression(TParser.NewExpressionContext ctx);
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
	 * Enter a parse tree produced by {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void enterConstantExpr(TParser.ConstantExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TParser#constantExpr}.
	 * @param ctx the parse tree
	 */
	void exitConstantExpr(TParser.ConstantExprContext ctx);
}