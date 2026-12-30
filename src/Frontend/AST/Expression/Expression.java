package Frontend.AST.Expression;

import Runtime.Context.ExecutionContext;
import Frontend.AST.Node;
import Runtime.Value.Value;

public interface Expression extends Node {
    Value evaluate(ExecutionContext context);
}