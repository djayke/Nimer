package Runtime.Operator.Template;

import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;

public final class TemplateExpression {

    private TemplateExpression() {}

    // ===============================================================
    //  One Operand Operation
    // ===============================================================
    public static Value evaluate(ExecutionContext context, Operator operator, Value operand) {
        TypeTemplate template = context.getTypeTemplateRegistry()
                .resolve(operator, operand.getType());

        return template.evaluate(operator, operand);
    }

    // ===============================================================
    //  Two Operand Operation
    // ===============================================================
    public static Value evaluate(ExecutionContext context, Operator operator, Value left, Value right) {
        TypeTemplate template = context.getTypeTemplateRegistry()
                .resolve( operator, left.getType(), right.getType() );

        return template.evaluate(operator, left, right);
    }
}