package AST.Interface;

import AST.Expression.Value;

public interface Evaluable {
    //Value evaluate(ExecutionContext context);
    Value evaluate();
}