package Frontend.AST.Statement;

import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Function.Method;
import Runtime.Value.Class;

import java.util.List;

public final class ClassDeclaration implements Statement {

    private final String name;
    private final String parentName;
    private final List<Statement> properties;
    private final List<Method> methods;
    private final List<Method> constructor;

    public ClassDeclaration(
            String name, String parentName,
            List<Statement> properties,
            List<Method> methods,
            List<Method> constructor) {

        this.name = name;
        this.parentName = parentName;
        this.properties = List.copyOf(properties);
        this.methods = List.copyOf(methods);
        this.constructor = constructor;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        Class parent = parentName == null
                ? null
                : context.symbol().getClass(parentName);

        if (parentName != null && parent == null) {
            throw new IllegalStateException("Undefined parent class: " + parentName);
        }

        Class classValue = new Class(
                name,
                parent,
                properties,
                methods,
                constructor
        );

        context.symbol().addClass(classValue);

        return ExecutionResult.NORMAL;
    }
}