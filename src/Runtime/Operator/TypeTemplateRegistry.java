package Runtime.Operator;

import Runtime.Exception.InvalidOperationException;
import Runtime.Value.Value;

import java.util.List;

public final class TypeTemplateRegistry {

    private final List<TypeTemplate> templates;

    public TypeTemplateRegistry(List<TypeTemplate> templates) {
        this.templates = List.copyOf(templates);
    }

    // ===============================================================
    //  One Operand Operation
    // ===============================================================
    public TypeTemplate resolve(Operator operator, Value.Type operand, int error) {
        List<TypeTemplate> matches = templates.stream()
                .filter(template -> template.supports(operator, operand))
                .toList();

        if (matches.isEmpty()) {
            throw new InvalidOperationException(operator, operand, error);
        }

        if (matches.size() > 1) {
            throw new IllegalStateException(
                    "Ambiguous unary operation: " + operator + " for " + operand
            );
        }

        return matches.get(0);
    }

    // ===============================================================
    //  Two Operand Operation
    // ===============================================================
    public TypeTemplate resolve(Operator operator, Value.Type left, Value.Type right, int error) {
        List<TypeTemplate> matches = templates.stream()
                .filter(template -> template.supports(operator, left, right))
                .toList();

        if (matches.isEmpty()) {
            throw new InvalidOperationException(operator, left, right, error);
        }

        if (matches.size() > 1) {
            throw new IllegalStateException(
                    "Ambiguous binary operation: " + operator + " for " + left + ", " + right
            );
        }

        return matches.get(0);
    }

}