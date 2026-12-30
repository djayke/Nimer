package Runtime.Value;

import Frontend.AST.Statement.DeclareStatement;
import Frontend.AST.Statement.Statement;
import Frontend.AST.Statement.FunctionDeclareSatement;
import Runtime.Context.ExecutionContext;
import Runtime.Function.Method;

import java.util.List;

public final class Class {

    private final String name;
    private final List<Statement> properties;
    private final List<Method> methods;
    private final List<Method> constructors;

    public Class(
            String name,
            List<Statement> properties,
            List<FunctionDeclareSatement> declarations,
            List<Method> constructor) {

        this.name = name;
        this.properties = List.copyOf(properties);
        this.methods = declarations.stream()
                .map(declaration -> new Method(
                        declaration.getName(),
                        declaration.getParameters(),
                        declaration.getBody()
                ))
                .toList();
        this.constructors = List.copyOf(constructor);

    }

    public String getName() {
        return name;
    }

    public List<Statement> getProperties() {
        return properties;
    }

    public List<Method> getMethods() {
        return methods;
    }

    public Method getConstructor(int argumentCount) {
        List<Method> matches = constructors.stream()
                .filter(method -> method.getParameters().size() == argumentCount)
                .toList();

        if (matches.size() != 1) {
            throw new IllegalArgumentException(
                    "No unique constructor found for " + name
                            + " with " + argumentCount + " arguments"
            );
        }

        return matches.get(0);
    }

    public Method getMethod(String name) {
        return methods.stream()
                .filter(method -> method.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public Obj instantiate(ExecutionContext context, List<Value> arguments) {
        ExecutionContext instanceContext = context.child();

        Obj instance = new Obj(this, instanceContext);

        instanceContext.symbol().declareVariable("this", Value.object(instance));

        for (Statement property : properties) {
            if (property instanceof DeclareStatement declaration) {
                declaration.initializeProperty(instanceContext, instance);
            } else {
                throw new IllegalStateException(
                        "Invalid class property declaration"
                );
            }
        }

        if (!constructors.isEmpty()) {
            Method constructor = getConstructor(arguments.size());
            constructor.invoke(arguments, context, instance);
        } else if (!arguments.isEmpty()) {
            throw new IllegalArgumentException(
                    "Constructor arguments provided for class: " + name
            );
        }

        return instance;
    }
}