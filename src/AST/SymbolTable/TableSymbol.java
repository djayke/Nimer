package AST.SymbolTable;

import AST.Expression.Value;

import java.util.HashMap;
import java.util.Map;

public class TableSymbol {

    private final Map<String, Value> var = new HashMap<>();
    private final Map<String, Method> func = new HashMap<>();

    private final TableSymbol parent;

    // Global scope
    public TableSymbol() {
        this(null);
    }

    // Local scope
    public TableSymbol(TableSymbol parent) {
        this.parent = parent;
    }

    // Declare a variable in current scope
    public void declareVariable(String id) {
        if (var.containsKey(id)) {
            throw new IllegalStateException(
                    "Variable already declared: " + id
            );
        }

        var.put(id, Value.VOID);

    }

    // Search variable in current scope and parents
    public Value getVariable(String id) {
        if (var.containsKey(id)) {
            return var.get(id);
        }

        if (parent != null) {
            return parent.getVariable(id);
        }

        throw new IllegalStateException(
                "Variable not declared: " + id
        );
    }

    // Assign an existing variable
    public Value assignVariable(String id, Value value) {
        if (var.containsKey(id)) {
            var.put(id, value);
            return value;
        }

        if (parent != null) {
            return parent.assignVariable(id, value);
        }

        throw new IllegalStateException(
                "Variable not declared: " + id
        );
    }

    public Method getFunction(String id) {
        // Local scope
        if (func.containsKey(id)) {
            return func.get(id);
        }

        // Parent scope
        if (parent != null) {
            return parent.getFunction(id);
        }

        return null;
    }

    public Method addFunction(Method method) {
        return func.put(method.id, method);
    }

    public void bind(String name, Value value) {
        this.declareVariable(name);
        this.assignVariable(name, value);
    }
}
