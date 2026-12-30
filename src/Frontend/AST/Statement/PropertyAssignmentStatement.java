package Frontend.AST.Statement;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Value.Obj;
import Runtime.Value.Value;

public final class PropertyAssignmentStatement implements Statement {

    private final Expression object;
    private final String property;
    private final Expression value;

    public PropertyAssignmentStatement(
            Expression object,
            String property,
            Expression value) {
        this.object = object;
        this.property = property;
        this.value = value;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        Value instance = object.evaluate(context);
        Obj obj = instance.asObject();

        Value result = value.evaluate(context);
        obj.set(property, result);

        return ExecutionResult.NORMAL;
    }
}