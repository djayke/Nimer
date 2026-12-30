package Frontend.AST.Statement;

import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Function.Method;

import java.util.List;

public final class FunctionDeclareSatement implements Statement {

    private final String name;
    private final List<String> parameters;
    private final BlockStatement body;

    public FunctionDeclareSatement(
            String name,
            List<String> parameters,
            BlockStatement body
    ) {
        this.name = name;
        this.parameters = List.copyOf(parameters);
        this.body = body;
    }

    public String getName() {
        return name;
    }

    public List<String> getParameters() {
        return parameters;
    }

    public BlockStatement getBody() {
        return body;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        Method method = new Method(
                name,
                parameters,
                body
        );

        context.symbol().addFunction(method);
        return ExecutionResult.NORMAL;
    }
}