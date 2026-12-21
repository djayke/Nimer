package AST.Interface;

import AST.Expression.Value;
import AST.SymbolTable.TableSymbol;

public final class ExecutionContext {

    private final TableSymbol symbols;

    public ExecutionContext(){
        this(new TableSymbol());
    }

    public ExecutionContext(TableSymbol symbols){
        this.symbols = symbols;
    }

    public TableSymbol symbol(){
        return symbols;
    }

    public ExecutionContext child(){
        return new ExecutionContext(
                new TableSymbol(symbols)
        );
    }

}
