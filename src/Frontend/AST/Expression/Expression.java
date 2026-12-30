package Frontend.AST.Expression;

import Runtime.Context.ExecutionContext;
import Frontend.AST.Node;
import Runtime.Value.Value;

//TODO: EXPRESSION CALCULABLE vs EXPRESSION ASSIGNABLE

public interface Expression extends Node {
    Value evaluate(ExecutionContext context);
    Value.Type getType(ExecutionContext context);
}