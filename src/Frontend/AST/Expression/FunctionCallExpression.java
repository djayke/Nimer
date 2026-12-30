package Frontend.AST.Expression;


import Runtime.Context.ExecutionContext;
import Runtime.Exception.UndefinedFunctionException;
import Runtime.Function.BoundMethod;
import Runtime.Function.Callable;
import Runtime.Function.CallableResolver;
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

        Callable callable;

        if (target instanceof VariableExpression variable) {
            callable = CallableResolver.resolve(
                    variable.getId(),
                    context,
                    error
            );
        } else {
            Value value = target.evaluate(context);
            callable = CallableResolver.resolve(value);
        }

        return callable.invoke(values, context);
    }
}
