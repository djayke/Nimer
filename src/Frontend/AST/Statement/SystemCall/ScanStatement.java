package Frontend.AST.Statement.SystemCall;

import Frontend.AST.Expression.Expression;
import Frontend.AST.Expression.AssignExpression.VariableExpression;
import Frontend.AST.Statement.Statement;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import Runtime.Value.Value;

import java.util.Scanner;

public final class ScanStatement implements Statement {
    private final Scanner INPUT = new Scanner(System.in);
    private final Expression expression;

    public ScanStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public ExecutionResult execute(ExecutionContext context) {
        if (!(expression instanceof VariableExpression variable)) {
            throw new IllegalArgumentException(
                    "Scan requires a variable"
            );
        }

        String input = INPUT.nextLine().trim();
        Value value = convert(input);
        context.symbol().assignVariable(variable.id(), value);
        return ExecutionResult.NORMAL;
    }

    private Value convert(String input) {
        if (input.equalsIgnoreCase("true")) return Value.bool(true);
        if (input.equalsIgnoreCase("false")) return Value.bool(false);

        try {
            return Value.number(Double.parseDouble(input));
        } catch (NumberFormatException ignored) {
            return Value.string(input);
        }
    }
}