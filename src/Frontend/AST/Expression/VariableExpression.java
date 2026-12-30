package Frontend.AST.Expression;

import Runtime.Exception.UndefinedVariableException;
import Runtime.Value.Value;
import Runtime.Context.ExecutionContext;

public class VariableExpression implements Expression {

    private final String id;
    private final int line;

    public VariableExpression(String ctx, int line)
    {
        this.id = ctx;
        this.line = line;
    }

    public String getId() {
        return id;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        try {
            return context.symbol().getVariable(id);
        } catch (UndefinedVariableException e) {
            try {
                Value instance = context.symbol().getVariable("this");

                if (instance.getType() == Value.Type.OBJECT) {
                    return instance.asObject().get(id);
                }

            } catch (UndefinedVariableException ignored) {
                // Aucun contexte d'instance.
            }
        }

        throw new UndefinedVariableException(id, line);
    }

}
