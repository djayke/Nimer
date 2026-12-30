package Runtime.Classes;

import Frontend.AST.Statement.Declaration.VariableDeclaration;
import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionContext;
import Runtime.Function.Method;
import Runtime.Value.Value;

import java.util.List;

public final class Class {

    private final String name;
    private final Class parent;
    private final List<Statement> properties;
    private final List<Method> methods;
    private final List<Method> constructors;

    public Class(
            String name,
            Class parent,
            List<Statement> properties,
            List<Method> declarations,
            List<Method> constructor) {

        this.name = name;
        this.parent = parent;
        this.properties = List.copyOf(properties);
        this.methods = List.copyOf(declarations);
        this.constructors = List.copyOf(constructor);

    }

    public Class(
            String name,
            List<Statement> properties,
            List<Method> declarations,
            List<Method> constructor) {
        this(name,null,List.copyOf(properties),List.copyOf(declarations),List.copyOf(constructor));
    }

    public String getName() {
        return name;
    }

    public Class getParent() {
        return parent;
    }


//    public Statement getProperty(String name) {
//        Statement property = properties.stream()
//                .filter(statement ->
//                        statement instanceof VariableDeclaration declaration
//                                && declaration.getName().equals(name))
//                .findFirst()
//                .orElse(null);
//
//        if (property != null) {
//            return property;
//        }
//
//        return parent != null ? parent.getProperty(name) : null;
//    }

    public Method getMethod(String name) {
        Method method = methods.stream()
                .filter(m -> m.getName().equals(name))
                .findFirst()
                .orElse(null);

        if (method != null) {
            return method;
        }

        return parent != null ? parent.getMethod(name) : null;
    }

//    public Method getConstructor(int argumentCount) {
//        List<Method> matches = constructors.stream()
//                .filter(method -> method.getParameters().size() == argumentCount)
//                .toList();
//
//        if (matches.size() == 1) {
//            return matches.get(0);
//        }
//
//        if (matches.size() > 1) {
//            throw new IllegalArgumentException("Ambiguous constructor for " + name);
//        }
//
//        if (parent != null) {
//            return parent.getConstructor(argumentCount);
//        }
//
//        throw new IllegalArgumentException("No constructor found for " + name + " with " + argumentCount + " arguments");
//    }

    public Method getDeclaredConstructor(int argumentCount) {
        List<Method> matches = constructors.stream()
                .filter(method -> method.getParameters().size() == argumentCount)
                .toList();

        if (matches.size() > 1) {
            throw new IllegalArgumentException("Ambiguous constructor for " + name);
        }

        return matches.isEmpty() ? null : matches.get(0);
    }


    public Obj instantiate(ExecutionContext context, List<Value> arguments) {
        ExecutionContext instanceContext = context.child();

        Obj instance = new Obj(this, instanceContext);

        instanceContext.symbol().declareVariable("this", Value.object(instance));

        // properties
        initializeProperties(instanceContext, instance);

        // constructor
        initializeConstructors(arguments, context, instance);

        return instance;
    }

    private void initializeProperties(
            ExecutionContext context,
            Obj instance) {

        if (parent != null) {
            parent.initializeProperties(context, instance);
        }

        for (Statement property : properties) {
            if (property instanceof VariableDeclaration declaration) {
                declaration.initializeProperty(context, instance);
            } else {
                throw new IllegalStateException("Invalid class property declaration");
            }
        }
    }

    private void initializeConstructors(
            List<Value> arguments,
            ExecutionContext context,
            Obj instance) {

        if (parent != null) {
            parent.initializeConstructors(arguments, context, instance);
        }

        Method constructor = getDeclaredConstructor(arguments.size());

        if (constructor != null) {
            constructor.invoke(arguments, context, instance);
        } else if (parent == null && !arguments.isEmpty()) {
            throw new IllegalArgumentException(
                    "No constructor found for " + name
            );
        }
    }
}