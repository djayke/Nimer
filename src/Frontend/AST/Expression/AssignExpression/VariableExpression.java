
package Frontend.AST.Expression.AssignExpression;

import Runtime.Exception.UndefinedVariableException;
import Runtime.Classes.Obj;
import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public record VariableExpression(String id, int line) implements AssignableExpression {

    @Override
    public Value evaluate(ExecutionContext context) {
        VariableReference reference = resolve(context);

        return reference.local()
                ? context.symbol().getVariable(id)
                : reference.instance().get(id);
    }

    @Override
    public Value assign(ExecutionContext context, Value value) {
        VariableReference reference = resolve(context);

        if (reference.local()) {
            return context.symbol().assignVariable(id, value);
        }

        reference.instance().set(id, value);
        return value;
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        VariableReference reference = resolve(context);

        return reference.local()
                ? context.symbol().getVariable(id).getType()
                : reference.instance().getPropertyType(id);
    }

    // =============================================================
    private record VariableReference(boolean local, Obj instance) {}

    private VariableReference resolve(ExecutionContext context) {
        if (context.symbol().hasVariable(id)) {
            return new VariableReference(true, null);
        }

        Obj instance = getThisObject(context);

        if (instance != null && instance.contains(id)) {
            return new VariableReference(false, instance);
        }

        throw new UndefinedVariableException(id, line);
    }

    private Obj getThisObject(ExecutionContext context) {
        if (!context.symbol().hasVariable("this")) {
            return null;
        }

        Value thisValue = context.symbol().getVariable("this");

        if (thisValue.getType() != Value.Type.OBJECT) {
            return null;
        }

        return thisValue.asObject();
    }
}
