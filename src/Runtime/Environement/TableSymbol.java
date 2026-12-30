package Runtime.Environement;

import Runtime.Exception.UndefinedVariableException;
import Runtime.Function.Method;
import Runtime.Value.Value;
import Runtime.Classes.Class;

import java.util.HashMap;
import java.util.Map;

public class TableSymbol {

    private final Map<String, Value> var = new HashMap<>();
    private final Map<String, Method> func = new HashMap<>();
    private final Map<String, Class> classes = new HashMap<>();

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

    public boolean hasVariable(String id) {
        if (var.containsKey(id)) {
            return true;
        }

        return parent != null && parent.hasVariable(id);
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

        return null;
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

    public void addClass(Class classe) {
        if (classes.containsKey(classe.getName())) {
            throw new IllegalStateException(
                    "Class already declared: " + classe.getName()
            );
        }

        classes.put(classe.getName(), classe);
    }

    public Class getClass(String name) {
        if (classes.containsKey(name)) {
            return classes.get(name);
        }

        if (parent != null) {
            return parent.getClass(name);
        }

        return null;
    }

    public void bindFunctionParameterWithArgument(String name, Value value) {
        declareVariable(name, value);
    }
}
