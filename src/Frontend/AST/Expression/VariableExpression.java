package Frontend.AST.Expression;

import Runtime.Exception.UndefinedVariableException;
import Runtime.Value.Obj;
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

        // Priorité aux variables locales et globales
        if (context.symbol().hasVariable(id)) {
            return context.symbol().getVariable(id);
        }

        // Ensuite, rechercher une propriété de l'instance courante
        if (context.symbol().hasVariable("this")) {
            Value thisValue = context.symbol().getVariable("this");

            if (thisValue.getType() == Value.Type.OBJECT) {
                Obj instance = thisValue.asObject();

                if (instance.contains(id)) {
                    return instance.get(id);
                }
            }
        }

        throw new UndefinedVariableException(id, line);
    }

}
