package AST.SymbolTable;

import AST.Expression.BlockExpression;
import AST.Expression.Expression;
import AST.Expression.FunctionExpression.ReturnExpression;
import Antlr.TParser;
import AST.Expression.Value;

import java.util.List;

public class Method {

    List<String> params;
    BlockExpression context;
    ReturnExpression return_;

    public Method(List<String> params, BlockExpression body, ReturnExpression ret) {
        this.params = params;
        this.context = body;
        this.return_ = ret;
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
                String param = params.get(i);
                Value argument = arguments.get(i);
                caller.table.declareVariable(param);
                caller.table.assignVariable(param, argument);
            }

            // Function body
            Expression blockExpression = caller.visit(this.context);
            blockExpression.evaluate();

            // Return
            if(this.return_ != null) {
                Expression returnCtx = caller.visit(this.return_.expr());
                return returnCtx.evaluate();
            }

            return Value.VOID;
        } finally {
            caller.table = previousScope;
        }
    }
}

