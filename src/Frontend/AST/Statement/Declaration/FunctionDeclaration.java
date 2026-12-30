package Frontend.AST.Statement.Declaration;

import Frontend.AST.Statement.BlockStatement;
import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Function.Method;
import Runtime.Value.Value;

import java.util.List;

public record FunctionDeclaration(String name, List<String> parameters, BlockStatement body,
                                  Value.Type returnType) implements Statement {

    public FunctionDeclaration(String name, List<String> parameters, BlockStatement body, Value.Type returnType) {
        this.name = name;
        this.parameters = List.copyOf(parameters);
        this.body = body;
        this.returnType = returnType;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        Method method = new Method(name, parameters, body, returnType);
        context.symbol().addFunction(method);
        return ExecutionResult.NORMAL;
    }
}