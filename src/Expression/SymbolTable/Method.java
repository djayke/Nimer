package Expression.SymbolTable;

import Antlr.TParser;
import Expression.Value;

import java.util.ArrayList;
import java.util.List;

import static Util.Util.IsDigit;

public class Method {

    ArrayList<String> params;
    TParser.BlockContext context;
    TParser.ReturnContext return_;

    public Method(ArrayList<String> params, TParser.BlockContext ctx, TParser.ReturnContext ret) {
        this.params = params;
        this.context = ctx;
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

        // Create a local scope linked to the previous one
        caller.table = new TableSymbol(previousScope);

        try {
            // Bind arguments to function parameters
            for (int i = 0; i < params.size(); i++) {
                String param = params.get(i);
                Value argument = arguments.get(i);
                caller.table.declareVariable(param);
                caller.table.assignVariable(param, argument);
            }

            // Execute function body
            Value result = caller.visit(this.context);

            // Evaluate return expression if present
            if (this.return_ != null) {
                result = caller.visit(this.return_.expr());
            }

            return result;
        } finally {
            caller.table = previousScope;
        }
    }
}

