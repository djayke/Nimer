package Frontend.AST.Expression;


import Frontend.AST.Expression.AssignExpression.VariableExpression;
import Runtime.Context.ExecutionContext;
import Runtime.Function.Callable.Callable;
import Runtime.Function.Callable.CallableResolver;
import Runtime.Value.Value;

import java.util.List;

public final class FunctionExpression implements Expression {

    private final Expression target;
    private final List<Expression> arguments;
    private final int error;

    public FunctionExpression(Expression target, List<Expression> arguments, int error) {
        this.target = target;
        this.arguments = List.copyOf(arguments);
        this.error = error;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        List<Value> values = arguments.stream()
                .map(argument -> argument.evaluate(context))
                .toList();

        return resolvedCallable( context ).invoke(values, context);
    }

    @Override
    public Value.Type getType(ExecutionContext context) {
        return resolvedCallable( context ).getReturnType();
    }

    // return callable Object
    private Callable resolvedCallable(ExecutionContext context){
        if (target instanceof VariableExpression variable) {
            return CallableResolver.resolve( variable.id(), context, error );
        } else {
           return CallableResolver.resolve( target.evaluate(context) );
        }
    }
}
