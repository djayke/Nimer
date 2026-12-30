
package Frontend.AST.Expression.AccessExpression;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Function.BoundMethod;
import Runtime.Function.Method;
import Runtime.Classes.Obj;
import Runtime.Value.Value;

public record MemberAccessExpression(Expression instance, Expression property) implements Expression {

    @Override
    public Value evaluate(ExecutionContext context) {
        Obj object = instance.evaluate(context).asObject();
        String name = property.evaluate(context).asString();

        if (object.contains(name))
            return object.get(name);

        Method method = object.getType().getMethod(name);

        if (method != null)
            return Value.method(new BoundMethod(method, object));

        throw new IllegalStateException("Undefined property or method: " + name);
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        Obj object = instance.evaluate(context).asObject();
        String name = property.evaluate(context).asString();

        if (object.contains(name)) {
            return object.getPropertyType(name);
        }

        if (object.getType().getMethod(name) != null) {
            return Value.Type.METHOD;
        }

        throw new IllegalStateException("Undefined property or method: " + name);
    }
}
