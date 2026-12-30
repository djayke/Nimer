
package Runtime.Operator.Template;

import Frontend.AST.Expression.AssignExpression.LitteralExpression;
import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Value.Value;

public final class TemplateExpression {

    private TemplateExpression() {}

    public static Value evaluate(ExecutionContext context, Operator operator, Expression operand, int error) {
        Value.Type type = operand.getType(context);

        if (type != Value.Type.DYNAMIC) {
            TypeTemplate template = resolve(context, operator, type, error);
            return template.evaluate(operator, operand, context).evaluate(context);
        }

        Value value = operand.evaluate(context);
        TypeTemplate template = resolve(context, operator, value.getType(), error);
        Expression expression = template.evaluate(operator, new LitteralExpression(value), context);
        return expression.evaluate(context);
    }

    public static Value evaluate(ExecutionContext context, Operator operator, Expression left, Expression right, int error) {
        Value.Type leftType = left.getType(context);
        Value.Type rightType = right.getType(context);

        if (!(leftType == Value.Type.DYNAMIC || rightType == Value.Type.DYNAMIC)) {
            TypeTemplate template = resolve( context, operator, leftType, rightType, error );
            return template.evaluate( operator, left, right, context ).evaluate(context);
        }

//        // Préserver le court-circuit même avec des types dynamiques.
//        if (operator == Operator.AND || operator == Operator.OR) {
//            Value leftValue = left.evaluate(context);
//
//            if (operator == Operator.AND && !leftValue.asBoolean()) {
//                return Value.bool(false);
//            }
//
//            if (operator == Operator.OR && leftValue.asBoolean()) {
//                return Value.bool(true);
//            }
//
//            Value rightValue = right.evaluate(context);
//            TypeTemplate template = resolve(context, operator, leftValue.getType(), rightValue.getType(), error);
//            Expression expression = template.evaluate(operator, new LitteralExpression(leftValue), new LitteralExpression(rightValue), context);
//            return expression.evaluate(context);
//        }

        // Chaque opérande est évalué exactement une fois.
        Value leftValue = left.evaluate(context);
        Value rightValue = right.evaluate(context);
        TypeTemplate template = resolve(context, operator, leftValue.getType(), rightValue.getType(), error);
        Expression expression = template.evaluate(operator, new LitteralExpression(leftValue), new LitteralExpression(rightValue), context);

        return expression.evaluate(context);
    }

    public static Value.Type getType(ExecutionContext context, Operator operator, Expression left, int error) {
        Value.Type type = left.getType(context);

        if (type == Value.Type.DYNAMIC)
            return Value.Type.DYNAMIC;

        TypeTemplate template = resolve(context, operator, left.getType(context), error);
        Expression expression = template.evaluate(operator, left, context);
        return expression.getType(context);
    }

    public static Value.Type getType(ExecutionContext context, Operator operator, Expression left, Expression right, int error) {
        Value.Type leftType = left.getType(context);
        Value.Type rightType = right.getType(context);

        if (leftType == Value.Type.DYNAMIC || rightType == Value.Type.DYNAMIC)
            return Value.Type.DYNAMIC;

        TypeTemplate template = resolve(context, operator, left.getType(context), right.getType(context), error);
        Expression expression = template.evaluate(operator, left, right, context);
        return expression.getType(context);
    }

    private static TypeTemplate resolve(ExecutionContext context, Operator operator, Value.Type operand, int error) {
        return context.getTypeTemplateRegistry().resolve(operator, operand, error);
    }

    private static TypeTemplate resolve(ExecutionContext context, Operator operator, Value.Type left, Value.Type right, int error) {
        return context.getTypeTemplateRegistry().resolve(operator, left, right, error);
    }
}

