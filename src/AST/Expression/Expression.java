package AST.Expression;

import AST.Node.SymbolTable.ExecutionContext;
import AST.Node.Node;
import AST.Node.SymbolTable.Value;

public interface Expression extends Node {
    Value evaluate(ExecutionContext context);
}