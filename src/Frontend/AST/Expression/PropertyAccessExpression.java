package Frontend.AST.Expression;

import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;

public final class PropertyAccessExpression implements Expression {
    private final Expression object;
    private final String property;

    public PropertyAccessExpression(Expression object, String property) {
        this.object = object;
        this.property = property;
    }

    public Expression getObject() {
        return object;
    }

    public String getProperty() {
        return property;
    }

    @Override
    public Value evaluate(ExecutionContext context) {
        Value instance = object.evaluate(context);

        return instance.asObject().get(property);
    }
}