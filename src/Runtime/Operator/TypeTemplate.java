package Runtime.Operator;

import Frontend.AST.Expression.Expression;
import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;

import java.util.List;

public interface TypeTemplate {
    boolean supports(Operator operator, Value.Type operand);
    boolean supports(Operator operator, Value.Type left, Value.Type right);

    Expression evaluate(Operator operator, Expression operand, ExecutionContext context);
    Expression evaluate(Operator operator, Expression left, Expression right, ExecutionContext context);
}