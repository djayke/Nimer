package Runtime.Classes;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class Obj {

    private final ExecutionContext context;
    private final Map<String, Value> properties = new LinkedHashMap<>();
    private final Map<String, Expression> computedProperties = new LinkedHashMap<>();
    private final Class type;

    public Obj(Class type, ExecutionContext context) {
        this.type = type;
        this.context = context;
    }

    public Class getType() {
        return type;
    }

    public Value get(String name) {
        Expression computed = computedProperties.get(name);

        if (computed != null) {
            return computed.evaluate(evaluationContext());
        }

        Value value = properties.get(name);

        if (value == null) {
            throw new IllegalStateException("Undefined property: " + name);
        }

        return value;
    }

    public void set(String name, Value value) {
        Objects.requireNonNull(name);
        Objects.requireNonNull(value);

        computedProperties.remove(name);
        properties.put(name, value);
    }

    public boolean contains(String name) {
        return properties.containsKey(name)
                || computedProperties.containsKey(name);
    }

    private ExecutionContext evaluationContext() {
        ExecutionContext local = context.child();

        local.symbol().declareVariable("this", Value.object(this));

        return local;
    }

    public boolean hasComputedProperty(String name) {
        return computedProperties.containsKey(name);
    }


    public void setComputed(String name, Expression expression) {
        Objects.requireNonNull(name);
        Objects.requireNonNull(expression);

        properties.remove(name);
        computedProperties.put(name, expression);
    }

    public Value.Type getPropertyType(String name) {
        Expression computed = computedProperties.get(name);

        if (computed != null) {
            return computed.getType(evaluationContext());
        }

        Value value = properties.get(name);

        if (value == null) {
            throw new IllegalStateException(
                    "Undefined property: " + name
            );
        }

        return value.getType();
    }

    @Override
    public String toString() {
        return properties.toString();
    }
}