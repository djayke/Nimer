package Frontend.AST.Statement;

import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Function.Method;
import Runtime.Value.Class;

import java.util.List;

public final class ClassDeclaration implements Statement {

    private final String name;
    private final List<Statement> properties;
    private final List<FunctionDeclareSatement> methods;
    private final List<Method> constructor;

    public ClassDeclaration(
            String name,
            List<Statement> properties,
            List<FunctionDeclareSatement> methods,
            List<Method> constructor) {

        this.name = name;
        this.properties = List.copyOf(properties);
        this.methods = List.copyOf(methods);
        this.constructor = constructor;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        Class classValue = new Class(
                name,
                properties,
                methods,
                constructor
        );

        context.symbol().addClass(classValue);

        return ExecutionResult.NORMAL;
    }
}