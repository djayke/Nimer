
package Runtime.Function.Callable;

import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;
import java.util.List;

public interface Callable {
    Value invoke(List<Value> arguments, ExecutionContext context);
    Value.Type getReturnType();
}
