package Runtime.Operator.Template;

import Runtime.Operator.Operator;
import Runtime.Operator.TypeTemplate;
import Runtime.Value.Obj;
import Runtime.Value.Value;
import Runtime.Function.BoundMethod;
import Runtime.Function.Method;

public final class ObjectTemplate implements TypeTemplate {

    @Override
    public boolean supports(Operator operator, Value.Type operand) {
        return false;
    }

    @Override
    public boolean supports(Operator operator, Value.Type left, Value.Type right) {
        return operator == Operator.MEMBER_ACCESS
                && left == Value.Type.OBJECT
                && right == Value.Type.STRING;
    }

    @Override
    public Value evaluate(Operator operator, Value operand) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Value evaluate(Operator operator, Value left, Value right) {
        if (operator != Operator.MEMBER_ACCESS) {
            throw new UnsupportedOperationException(
                    "Unsupported object operator: " + operator
            );
        }

        Obj instance = left.asObject();
        String property = right.asString();

        if (instance.contains(property)) {
            return instance.get(property);
        }

        Method method = instance.getType().getMethod(property);

        if (method != null) {
            return Value.method(new BoundMethod(method, instance));
        }

        throw new IllegalStateException("Undefined property or method: " + property);
    }
}