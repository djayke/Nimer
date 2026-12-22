package AST.Statement;

import AST.Node.SymbolTable.ExecutionContext;
import AST.Node.Node;

public interface Statement extends Node {
    void execute(ExecutionContext context);
}