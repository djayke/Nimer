package Frontend.AST.Expression;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Class;
import Runtime.Value.Obj;
import Runtime.Value.Value;

import java.util.List;

public final class NewExpression implements Expression {

    private final String className;
    private final List<Expression> arguments;

    public NewExpression(String className, List<Expression> arguments) {
        this.className = className;
        this.arguments = List.copyOf(arguments);;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Class classe = context.symbol().getClass(className);

        if (classe == null) {
            throw new IllegalStateException(
                    "Undefined class: " + className
            );
        }

        List<Value> values = arguments.stream()
                .map(argument -> argument.evaluate(context))
                .toList();

        Obj instance = classe.instantiate(context, values);

        return Value.object(instance);
    }
}