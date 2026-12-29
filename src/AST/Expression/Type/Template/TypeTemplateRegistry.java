package AST.Expression.Type.Template;

import AST.Expression.Operator.Operator;
import AST.Node.SymbolTable.Value;

import java.util.List;

public final class TypeTemplateRegistry {

    private final List<TypeTemplate> templates;

    public TypeTemplateRegistry(List<TypeTemplate> templates) {
        this.templates = List.copyOf(templates);
    }

    // ===============================================================
    //  One Operand Operation
    // ===============================================================
    public TypeTemplate resolve(Operator operator, Value.Type operand) {
        List<TypeTemplate> matches = templates.stream()
                .filter(template -> template.supports(operator, operand))
                .toList();

        String messageIsEmpty = "Unsupported unary operation: " + operator + " for " + operand;
        String messageIfAmbiguous = "Ambiguous unary operation: " + operator + " for " + operand;

        return validateMatches(matches, messageIsEmpty, messageIfAmbiguous);
    }

    // ===============================================================
    //  Two Operand Operation
    // ===============================================================
    public TypeTemplate resolve(Operator operator, Value.Type left, Value.Type right) {
        List<TypeTemplate> matches = templates.stream()
                .filter(template -> template.supports(operator, left, right))
                .toList();

        String messageIsEmpty = "Unsupported binary operation: " + operator + " for " + left + ", " + right;
        String messageIfAmbiguous = "Ambiguous binary operation: " + operator + " for " + left + ", " + right;

        return validateMatches(matches, messageIsEmpty, messageIfAmbiguous);
    }


    // ===============================================================
    //  validation
    // ===============================================================
    /**
     * Private function hoilding validation for resolve
     * @param matches
     * @param messageIfEmpty
     * @param messageIfAmbiguous
     * @return
     */
    private TypeTemplate validateMatches(List<TypeTemplate> matches, String messageIfEmpty, String messageIfAmbiguous) {
        if (matches.isEmpty()) {
            throw new UnsupportedOperationException(messageIfEmpty);
        }

        if (matches.size() > 1) {
            throw new IllegalStateException(messageIfAmbiguous);
        }

        return matches.get(0);
    }
}