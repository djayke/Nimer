package AST.Node.SymbolTable;

import AST.Expression.Type.Template.TypeTemplateRegistry;

public final class ExecutionContext {

    private final TableSymbol symbols;
    private final TypeTemplateRegistry typeTemplateRegistry;

    public ExecutionContext() {
        this(new TableSymbol(), PrimitiveTypeRegistry.create());
    }

    public ExecutionContext(TableSymbol symbols, TypeTemplateRegistry typeTemplateRegistry) {
        this.symbols = symbols;
        this.typeTemplateRegistry = typeTemplateRegistry;
    }

    public TableSymbol symbol() {
        return symbols;
    }

    public TypeTemplateRegistry getTypeTemplateRegistry() {
        return typeTemplateRegistry;
    }

    public ExecutionContext child() {
        return new ExecutionContext(
                new TableSymbol(symbols),
                typeTemplateRegistry
        );
    }
}