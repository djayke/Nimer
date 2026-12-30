package Runtime.Value;

import Frontend.AST.Statement.DeclareStatement;
import Frontend.AST.Statement.Statement;
import Frontend.AST.Statement.FunctionDeclareSatement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Function.Method;

import java.util.List;

public final class Class {

    private final String name;
    private final List<Statement> properties;
    private final List<Method> methods;

    public Class(
            String name,
            List<Statement> properties,
            List<FunctionDeclareSatement> declarations) {

        this.name = name;
        this.properties = List.copyOf(properties);

        this.methods = declarations.stream()
                .map(declaration -> new Method(
                        declaration.getName(),
                        declaration.getParameters(),
                        declaration.getBody()
                ))
                .toList();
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

    public Method getMethod(String name) {
        return methods.stream()
                .filter(method -> method.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public Obj instantiate(ExecutionContext context) {
        Obj instance = new Obj(this);

        ExecutionContext instanceContext = context.child();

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
        return instance;
    }
}