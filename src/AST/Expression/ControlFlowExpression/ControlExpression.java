package AST.Expression.ControlFlowExpression;

public class ControlExpression {
//
//    public static Expression IfExpression(TParser.If_statContext ctx, AbstractSyntaxTree abstractSyntaxTree)
//    {
//        List<TParser.Condition_blockContext> conditions =  ctx.condition_block();
//        boolean evaluatedBlock = false;
//        for(TParser.Condition_blockContext condition : conditions) {
//            Expression conditionExpression = abstractSyntaxTree.visit(condition.expr());
//            Value evaluated = conditionExpression.evaluate();
//            if(evaluated.asBoolean()) {
//                evaluatedBlock = true;
//                // evaluate this block whose expr==true
//                Expression blockExpression = abstractSyntaxTree.visit(condition.stat_block());
//                blockExpression.evaluate();
//                break;
//            }
//        }
//
//        if(!evaluatedBlock && ctx.stat_block() != null) {
//            // evaluate the else-stat_block (if present == not null)
//            Expression blockExpression = abstractSyntaxTree.visit(ctx.stat_block());
//            blockExpression.evaluate();
//        }
//
//        return new LitteralExpression(Value.VOID);
//    }
//
//    public static Expression WhileExpression(TParser.While_statContext ctx, AbstractSyntaxTree abstractSyntaxTree)
//    {
//        Expression conditionExpression = abstractSyntaxTree.visit(ctx.expr());
//
//        while(conditionExpression.evaluate().asBoolean()) {
//            // evaluate the code block
//            Expression blockExpression = abstractSyntaxTree.visit(ctx.stat_block());
//            blockExpression.evaluate();
//        }
//
//        return new LitteralExpression(Value.VOID);
//    }
//
//    public static Expression ForExpression(TParser.For_statContext ctx, AbstractSyntaxTree abstractSyntaxTree)
//    {
//        // declaration
//        abstractSyntaxTree.visit(ctx.assignment(0)).evaluate();
//
//        // Condititon
//        Expression conditionExpression = abstractSyntaxTree.visit(ctx.expr());
//        Value value = conditionExpression.evaluate();
//
//        while(value.asBoolean()){
//
//            // evaluate the block
//            Expression blockExpression = abstractSyntaxTree.visit(ctx.stat_block());
//            blockExpression.evaluate();
//
//            //
//            conditionExpression = abstractSyntaxTree.visit(ctx.expr());
//            value = conditionExpression.evaluate();
//
//            // reasigm
//            abstractSyntaxTree.visit(ctx.assignment(1)).evaluate();
//        }
//
//        return new LitteralExpression(Value.VOID);
//    }
//

}
