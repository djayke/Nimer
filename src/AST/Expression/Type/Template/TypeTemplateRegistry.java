package AST.Expression.Type.Template;

import AST.Expression.Operator.Operator;
import AST.Node.SymbolTable.Value;

import java.util.List;

public final class TypeTemplateRegistry {

    private final List<TypeTemplate> templates;

    public TypeTemplateRegistry(List<TypeTemplate> templates) {
        this.templates = List.copyOf(templates);
    }

    public TypeTemplate resolve(Operator operator, Value.Type operand) {
        return templates.stream()
                .filter(template -> template.supports(operator, operand))
                .findFirst()
                .orElseThrow(() ->
                        new UnsupportedOperationException(
                                "Unsupported unary operation: "
                                        + operator + " for " + operand
                        )
                );
    }

    public TypeTemplate resolve(Operator operator, Value.Type left, Value.Type right) {
        return templates.stream()
                .filter(template -> template.supports(operator, left, right))
                .findFirst()
                .orElseThrow(() ->
                        new UnsupportedOperationException(
                                "Unsupported binary operation: "
                                        + operator + " for "
                                        + left + ", " + right
                        )
                );
    }
}