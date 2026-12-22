package AST.Node.SymbolTable;

import AST.Expression.Type.BooleanTemplate;
import AST.Expression.Type.NumberTemplate;
import AST.Expression.Type.StringTemplate;
import AST.Expression.Type.Template.TypeTemplateRegistry;

import java.util.List;

public final class PrimitiveTypeRegistry {

    private PrimitiveTypeRegistry() {}

    public static TypeTemplateRegistry create() {
        return new TypeTemplateRegistry(
                List.of(
                        new NumberTemplate(),
                        new StringTemplate(),
                        new BooleanTemplate()
                )
        );
    }
}