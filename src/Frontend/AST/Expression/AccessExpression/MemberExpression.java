package Frontend.AST.Expression.AccessExpression;

import Frontend.AST.Expression.AssignExpression.AssignableExpression;
import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Classes.Obj;
import Runtime.Value.Value;

public record MemberExpression(Expression instance, Expression property) implements AssignableExpression {

    @Override
    public Value evaluate(ExecutionContext context) {
        Obj object = instance.evaluate(context).asObject();
        String name = property.evaluate(context).asString();

        return object.get(name);
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        Obj object = instance.evaluate(context).asObject();
        String name = property.evaluate(context).asString();

        return object.getPropertyType(name);
    }

    @Override
    public Value assign(ExecutionContext context, Value value) {
        Obj object = instance.evaluate(context).asObject();
        String name = property.evaluate(context).asString();

        if (!object.contains(name) && object.getType().getMethod(name) != null) {
            throw new IllegalStateException("Cannot assign to method: " + name);
        }

        object.set(name, value);
        return value;
    }
}
