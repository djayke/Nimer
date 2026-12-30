package Runtime.Value;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class Obj {

    private final Map<String, Value> properties = new LinkedHashMap<>();
    private final Class type;

    public Obj(Class type) {
        this.type = type;
    }

    public Class getType() {
        return type;
    }

    public Value get(String name) {
        Value value = properties.get(name);

        if (value == null) {
            throw new IllegalStateException("Undefined property: " + name);
        }

        return value;
    }

    public void set(String name, Value value) {
        properties.put(
                Objects.requireNonNull(name),
                Objects.requireNonNull(value)
        );
    }

    public boolean contains(String name) {
        return properties.containsKey(name);
    }

    @Override
    public String toString() {
        return properties.toString();
    }
}