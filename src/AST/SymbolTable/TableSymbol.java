package AST.SymbolTable;

import AST.Expression.TypeExpression.Type.Type;
import AST.Expression.Value;
import AST.SymbolTable.Definition.Method;
import AST.SymbolTable.Definition.Variable;

import java.util.HashMap;
import java.util.Map;

public class TableSymbol {


    private final Map<String, Variable> var = new HashMap<>();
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
    public void declareVariable(String id, Type type) {
        if (var.containsKey(id)) {
            throw new IllegalStateException(
                    "Variable already declared: " + id
            );
        }

        var.put(id, new Variable(type));

    }

    // Search variable in current scope and parents
    public Variable getVariable(String id) {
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
    public Variable assignVariable(String id, Value value) {
        if (var.containsKey(id)) {
            Variable current = var.get(id);

            if (current.getType() != value.getType()) {
                throw new IllegalArgumentException(
                        "Type mismatch for variable: " + id
                );
            }

            current.setValue(value);
            return current;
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

    public Method addFunc(String id, Method method) {
        return func.put(id, method);
    }
}
