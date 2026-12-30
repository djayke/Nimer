package Runtime.Operator.Template;

import Runtime.Context.ExecutionContext;
import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Value.Class;
import Runtime.Value.MemberReference;
import Runtime.Value.Obj;
import Runtime.Value.Value;
import Runtime.Function.BoundMethod;
import Runtime.Function.Method;

import java.util.List;

public final class ObjectTemplate implements TypeTemplate {

    @Override
    public boolean supports(Operator operator, Value.Type operand) {
        return false;
    }

    @Override
    public boolean supports(Operator operator, Value.Type left, Value.Type right) {
        return switch (operator) {
            case MEMBER_ACCESS, MEMBER_REFERENCE ->
                    left == Value.Type.OBJECT && right == Value.Type.STRING;

            case MEMBER_ASSIGNMENT ->
                    left == Value.Type.REFERENCE;

            default -> false;
        };
    }
    @Override
    public Value evaluate(Operator operator, Value operand, ExecutionContext context) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Value evaluate(Operator operator, Value left, Value right, ExecutionContext context) {
        if (operator == Operator.MEMBER_ACCESS) {
            Obj instance = left.asObject();
            String property = right.asString();

            if (instance.contains(property)) {
                return instance.get(property);
            }

            Method method = instance.getType().getMethod(property);

            if (method != null) {
                return Value.method(new BoundMethod(method, instance));
            }

            throw new IllegalStateException(
                    "Undefined property or method: " + property
            );
        }

        if (operator == Operator.MEMBER_REFERENCE) {
            Obj instance = left.asObject();
            String property = right.asString();

            if (!instance.contains(property)) {
                throw new IllegalStateException(
                        "Undefined property: " + property
                );
            }

            return Value.reference(new MemberReference(instance, property));
        }

        if (operator == Operator.MEMBER_ASSIGNMENT) {
            MemberReference reference = left.asReference();

            reference.getInstance().set(
                    reference.getProperty(),
                    right
            );

            return right;
        }

        throw new UnsupportedOperationException(
                "Unsupported object operator: " + operator
        );
    }
}