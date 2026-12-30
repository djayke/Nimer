package Runtime.Environement;

import Runtime.Exception.UndefinedVariableException;
import Runtime.Function.Method;
import Runtime.Value.Value;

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
    public void declareVariable(String id, Value val) {
        if(var.containsKey(id)) {
            throw new IllegalStateException(
                    "Variable already declared: " + id
            );
        }

        var.put(id, val);
    }

    // Search variable in current scope and parents
    public Value getVariable(String id) {
        if (var.containsKey(id)) {
            return var.get(id);
        }

        if (parent != null) {
            return parent.getVariable(id);
        }

        throw new UndefinedVariableException(id);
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

        throw new UndefinedVariableException(id);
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

        throw new UndefinedVariableException(id);
    }

    public void addFunction(Method method) {
        String name = method.getName();

        if (func.containsKey(name)) {
            throw new IllegalStateException(
                    "Function already declared: " + name
            );
        }

        func.put(name, method);
    }



    public void bindFunctionParameterWithArgument(String name, Value value) {
        declareVariable(name, value);
    }
}
