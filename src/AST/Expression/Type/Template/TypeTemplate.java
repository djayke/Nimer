package AST.Expression.Type.Template;

import AST.Expression.Operator.Operator;
import AST.Node.SymbolTable.Value;

public interface TypeTemplate {
    boolean supports(Operator operator, Value.Type operand);
    boolean supports(Operator operator, Value.Type left, Value.Type right);

    Value evaluate(Operator operator, Value operand);
    Value evaluate(Operator operator, Value left, Value right);
}