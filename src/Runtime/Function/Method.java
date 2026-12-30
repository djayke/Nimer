package Runtime.Function;

import Frontend.AST.Statement.BlockStatement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Classes.Obj;
import Runtime.Function.Callable.Callable;
import Runtime.Value.Value;

import java.util.List;

    public final class Method implements Callable {

        private final String name;
        private final List<String> parameters;
        private final BlockStatement body;
        private final Value.Type returnType;


        public Method(String name, List<String> parameters, BlockStatement body, Value.Type returnType) {
            this.name = name;
            this.parameters = List.copyOf(parameters);
            this.body = body;
            this.returnType = returnType;
        }

        public Value invoke(List<Value> arguments, ExecutionContext context, Obj instance) {
            ExecutionContext localContext = context.child();
            localContext.symbol().declareVariable("this", Value.object(instance));
            return execute(arguments, localContext);
        }

        @Override
        public Value invoke(List<Value> arguments, ExecutionContext context) {
            ExecutionContext localContext = context.child();
            return execute(arguments, localContext);
        }

        @Override
        public Value.Type getReturnType() {
            return returnType;
        }

        private Value execute(List<Value> arguments, ExecutionContext localContext) {
            if (arguments.size() != parameters.size()) {
                throw new IllegalArgumentException(
                        "Function '" + name + "' expects "
                                + parameters.size() + " arguments, received "
                                + arguments.size()
                );
            }

            for (int i = 0; i < parameters.size(); i++) {
                localContext.symbol().bindFunctionParameterWithArgument(
                        parameters.get(i),
                        arguments.get(i)
                );
            }

            ExecutionResult result = body.execute(localContext);

            if (result.getType() == ExecutionResult.Type.RETURN) {
                return result.getValue();
            }

            return Value.VOID;
        }

        public String getName() {
            return name;
        }

        public List<String> getParameters() {
            return parameters;
        }
    }
