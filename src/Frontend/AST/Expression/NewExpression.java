package Frontend.AST.Expression;

import Runtime.Context.ExecutionContext;
import Runtime.Classes.Class;
import Runtime.Classes.Obj;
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
        Class classes = context.symbol().getClass(className);

        if (classes == null) {
            throw new IllegalStateException("Undefined class: " + className);
        }

        List<Value> values = arguments.stream()
                .map(argument -> argument.evaluate(context))
                .toList();

        Obj instance = classes.instantiate(context, values);

        return Value.object(instance);
    }


    @Override
    public Value.Type getType(ExecutionContext context) {
        Class classes = context.symbol().getClass(className);

        if (classes == null) {
            throw new IllegalStateException("Undefined class: " + className);
        }

        return Value.Type.OBJECT;
    }
}