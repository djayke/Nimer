package Frontend.AST.Expression;


import Runtime.Context.ExecutionContext;
import Runtime.Exception.UndefinedFunctionException;
import Runtime.Function.Method;
import Runtime.Value.Value;

import java.util.List;

public final class FunctionCallExpression implements Expression {

    private final String name;
    private final List<Expression> arguments;
    private final int error;

    public FunctionCallExpression(String name, List<Expression> arguments, int error) {
        this.name = name;
        this.arguments = List.copyOf(arguments);
        this.error = error;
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
            throw new UndefinedFunctionException(name, error);

        // Invoke la valeur dans un context avec "environement metadata required"
        return method.invoke(values, context);
    }
}
