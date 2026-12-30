package Frontend.AST.Expression;


import Runtime.Context.ExecutionContext;
import Runtime.Exception.UndefinedFunctionException;
import Runtime.Function.Method;
import Runtime.Value.Obj;
import Runtime.Value.Value;

import java.util.List;

public final class FunctionCallExpression implements Expression {

    private final Expression target;
    private final List<Expression> arguments;
    private final int error;

    public FunctionCallExpression(Expression target, List<Expression> arguments, int error) {
        this.target = target;
        this.arguments = List.copyOf(arguments);
        this.error = error;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        List<Value> values = arguments.stream()
                .map(argument -> argument.evaluate(context))
                .toList();

        // Appel d'une fonction globale
        if (target instanceof VariableExpression variable) {
            Method method = context.symbol().getFunction(variable.getId());

            if (method == null)
                throw new UndefinedFunctionException(variable.getId(), error);

            return method.invoke(values, context);
        }

        // Appel d'une méthode d'instance
        if (target instanceof PropertyAccessExpression property) {
            Value instanceValue = property.getObject().evaluate(context);
            Obj instance = instanceValue.asObject();

            Method method = instance.getType().getMethod(property.getProperty());

            if (method == null) {
                throw new UndefinedFunctionException(property.getProperty(), error);
            }

            return method.invoke(values, context, instance);
        }

        throw new IllegalStateException("Invalid function call target");
    }
}
