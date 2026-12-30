package Frontend.AST.Statement;

import Runtime.Context.ExecutionContext;
import Frontend.AST.Node;

public interface Statement extends Node {
    void execute(ExecutionContext context);
}