package AST.Expression;


import AST.Node.SymbolTable.ExecutionContext;
import AST.Node.SymbolTable.Method;
import AST.Node.SymbolTable.Value;

import java.util.List;

public final class FunctionCallExpression implements Expression {

    private final String name;
    private final List<Expression> arguments;

    public FunctionCallExpression(String name, List<Expression> arguments) {
        this.name = name;
        this.arguments = List.copyOf(arguments);
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        // Extract arguments from List of expressions
        List<Value> values = arguments.stream()
                .map( argument -> argument.evaluate(context) ).toList();

        // Find method / function from context
        Method method = context.symbol().getFunction(name);

        // Erreur si methode est introuvable (risque pas d'arrive)
        if (method == null)
            throw new RuntimeException("Undefined function: " + name);

        // Invoke la valeur dans un context avec "environement metadata required"
        return method.invoke(values, context);
    }
}
