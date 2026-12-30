package Runtime.Operator.Template;

import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;

import java.util.List;

public final class TemplateExpression {

    private TemplateExpression() {}

    // ===============================================================
    //  One Operand Operation
    // ===============================================================
    public static Value evaluate(ExecutionContext context, Operator operator, Value operand, int error) {
        TypeTemplate template = context.getTypeTemplateRegistry()
                .resolve(operator, operand.getType(), error);

        return template.evaluate(operator, operand, context);
    }

    // ===============================================================
    //  Two Operand Operation
    // ===============================================================
    public static Value evaluate(ExecutionContext context, Operator operator, Value left, Value right, int error) {
        TypeTemplate template = context.getTypeTemplateRegistry()
                .resolve( operator, left.getType(), right.getType(), error );

        return template.evaluate(operator, left, right, context);
    }
}