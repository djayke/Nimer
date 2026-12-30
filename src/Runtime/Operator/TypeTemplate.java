package Runtime.Operator;

import Runtime.Context.ExecutionContext;
import Runtime.Value.Value;

import java.util.List;

public interface TypeTemplate {
    boolean supports(Operator operator, Value.Type operand);
    boolean supports(Operator operator, Value.Type left, Value.Type right);

    Value evaluate(Operator operator, Value operand, ExecutionContext context);
    Value evaluate(Operator operator, Value left, Value right, ExecutionContext context);

}