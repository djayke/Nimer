package Runtime.Function;

import Runtime.Context.ExecutionContext;
import Runtime.Value.Obj;
import Runtime.Value.Value;

import java.util.List;

public record BoundMethod(Method method, Obj instance) implements Callable {

    @Override
    public Value invoke(List<Value> arguments, ExecutionContext context) {
        return method.invoke(arguments, context, instance);
    }
}