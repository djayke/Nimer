package Runtime.Function.Callable;

import Runtime.Context.ExecutionContext;
import Runtime.Exception.UndefinedFunctionException;
import Runtime.Classes.Obj;
import Runtime.Function.BoundMethod;
import Runtime.Function.Method;
import Runtime.Value.Value;

public final class CallableResolver {

    private CallableResolver() {}

    public static Callable resolve(String id, ExecutionContext context, int error) {

        // Variable contenant un callable
        if (context.symbol().hasVariable(id)) {
            Value value = context.symbol().getVariable(id);

            if (value.getType() != Value.Type.METHOD) {
                throw new IllegalStateException(
                        "Variable is not callable: " + id
                );
            }

            return value.asMethod();
        }

        // Fonction globale
        Method method = context.symbol().getFunction(id);

        if (method != null) {
            return method;
        }

        // Méthode de l'instance courante
        if (context.symbol().hasVariable("this")) {
            Value thisValue = context.symbol().getVariable("this");

            if (thisValue.getType() == Value.Type.OBJECT) {
                Obj instance = thisValue.asObject();
                method = instance.getType().getMethod(id);

                if (method != null) {
                    return new BoundMethod(method, instance);
                }
            }
        }

        throw new UndefinedFunctionException(id, error);
    }

    public static Callable resolve(Value value) {
        if (value.getType() != Value.Type.METHOD) {
            throw new IllegalStateException("Invalid function call target");
        }

        return value.asMethod();
    }
}