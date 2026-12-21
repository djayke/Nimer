package AST.SymbolTable;

import AST.Expression.Expression;
import AST.Expression.Statement.FunctionStatement.BlockExpression;
import AST.Expression.Statement.FunctionStatement.ReturnExpression;
import AST.Expression.Value;
import AST.Interface.ExecutionContext;

import java.util.ArrayList;
import java.util.List;

public class Method  {

    protected final String id;
    protected final Parameter parameters;
    protected final BlockExpression blockExpr;
    protected final ReturnExpression returnExpr;

    public Method(
            String id,
            Parameter parameters,
            BlockExpression blockExpr,
            ReturnExpression returnExpr) {

        this.id = id;
        this.parameters = parameters;
        this.blockExpr = blockExpr;
        this.returnExpr = returnExpr;
    }

    public Value call(List<Value> arguments, ExecutionContext context) {
        if (arguments.size() != parameters.size()) {
            throw new IllegalArgumentException("Function expects " + parameters.size()
                    + " arguments but received " + arguments.size()
            );
        }

        // init local enviromenet for method
        ExecutionContext localScopeContext = context.child();

        // bind arguments value for variable parameter as it add it in local enviromenet
        for (int i = 0; i < parameters.size(); i++)
            localScopeContext.symbol().bind( parameters.get(i), arguments.get(i) );

        // Function body
        blockExpr.evaluate(localScopeContext);

        // Return when method return value
        if(this.returnExpr != null) {
            return returnExpr.evaluate(localScopeContext);
        }

        return Value.VOID;
    }

}
