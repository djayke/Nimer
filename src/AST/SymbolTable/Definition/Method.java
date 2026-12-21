package AST.SymbolTable.Definition;

import AST.AbstractSyntaxTree;
import AST.Statement.BranchStatement.BlockExpression;
import AST.Statement.BranchStatement.FunctionStatement.ReturnExpression;
import AST.Expression.Value;
import AST.SymbolTable.TableSymbol;

import java.util.List;

public class Method {

    private final List<Parameter> params;
    private final BlockExpression blockExpression;
    private final ReturnExpression returnCtx;

    public Method(List<Parameter> params, BlockExpression body, ReturnExpression ret) {
        this.params = params;
        this.blockExpression = body;
        this.returnCtx = ret;
    }

    public Value call(List<Value> arguments, AbstractSyntaxTree caller) {
        if (arguments.size() != params.size()) {
            throw new IllegalArgumentException("Function expects " + params.size()
                                             + " arguments but received " + arguments.size()
            );
        }

        // Preserve current execution environment
        TableSymbol previousScope = caller.table;

        // Local Scope linked to previous one
        caller.table = new TableSymbol(previousScope);

        try {
            // Bind arguments to function parameters
            for (int i = 0; i < params.size(); i++) {
                Parameter param = params.get(i);
                Value argument = arguments.get(i);
                caller.table.declareVariable(param.getId(), param.getType());
                caller.table.assignVariable(param.getId(), argument);
            }

            // Function body
            blockExpression.evaluate();

            // Return
            if(this.returnCtx != null) {
                return returnCtx.evaluate();
            }

            return Value.VOID;
        } finally {
            caller.table = previousScope;
        }
    }
}

