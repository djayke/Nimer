package AST.Expression.Statement.FunctionStatement;

import AST.Expression.Expression;
import AST.Interface.ExecutionContext;
import AST.Expression.Value;
import AST.SymbolTable.Method;

import java.util.ArrayList;
import java.util.List;

public class FunctionCallExpression extends Expression {

    private final String id;
    private final List<Expression> arguments;

    public FunctionCallExpression(String id, List<Expression> arguments)
    {
        this.id = id;
        this.arguments = arguments;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Method method = context.symbol().getFunction(id);
        if (method == null) {
            throw new RuntimeException("Function not declared: " + id);
        }

        List<Value> values = new ArrayList<>();
        for(Expression arg : arguments){
            values.add(evaluateExpression(arg,context));
        }

        return method.call(values, context);
    }

}
