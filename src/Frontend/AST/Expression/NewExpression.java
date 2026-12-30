package Frontend.AST.Expression;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Class;
import Runtime.Value.Obj;
import Runtime.Value.Value;

public final class NewExpression implements Expression {

    private final String className;

    public NewExpression(String className) {
        this.className = className;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Class classe = context.symbol().getClass(className);

        if (classe == null) {
            throw new IllegalStateException(
                    "Undefined class: " + className
            );
        }

        Obj instance = classe.instantiate(context);

        return Value.object(instance);
    }
}