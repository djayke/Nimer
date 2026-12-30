package Frontend.AST.Statement;

import Runtime.Context.ExecutionContext;
import Frontend.AST.Node;
import Runtime.Context.ExecutionResult;

public interface Statement extends Node {
    ExecutionResult execute(ExecutionContext context);
}