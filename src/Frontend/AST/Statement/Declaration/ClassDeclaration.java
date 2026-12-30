package Frontend.AST.Statement.Declaration;

import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Function.Method;
import Runtime.Classes.Class;

import java.util.List;

public record ClassDeclaration(String name, String parentName, List<Statement> properties, List<Method> methods,
                               List<Method> constructor) implements Statement {

    public ClassDeclaration(String name, String parentName, List<Statement> properties, List<Method> methods, List<Method> constructor) {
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