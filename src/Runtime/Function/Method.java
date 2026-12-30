package Runtime.Function;

import Frontend.AST.Statement.BlockStatement;
import Runtime.Context.ExecutionContext;
import Runtime.Exception.ReturnSignal;
import Runtime.Value.Value;

import java.util.List;

    public final class Method  {

        private final String name;
        private final List<String> parameters;
        private final BlockStatement body;

        public Method(String name, List<String> parameters, BlockStatement body) {
            this.name = name;
            this.parameters = List.copyOf(parameters);
            this.body = body;
        }

        public Value invoke(List<Value> arguments, ExecutionContext context) {
            // pre validation argument fit le nombre param
            if (arguments.size() != parameters.size()) {
                throw new IllegalArgumentException(
                        "Function '" + name + "' expects "
                                + parameters.size() + " arguments, received "
                                + arguments.size()
                );
            }

            // local scope
            ExecutionContext localContext = context.child();

            // bind arguments value on parameter declaration for the local scope
            for (int i = 0; i < parameters.size(); i++)
                localContext.symbol().bindFunctionParameterWithArgument( parameters.get(i), arguments.get(i) );

            // return signal catch exception from outter method perspective
            try {
                body.execute(localContext);
            } catch (ReturnSignal signal) {
                return signal.getValue();
            }

            // This void the type of a function into a easy duct-tape way to cancel one
            return Value.VOID;
        }

        public String getName() {
            return name;
        }

}
