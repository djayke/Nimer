package AST.Expression;

import AST.Interface.Evaluable;

public abstract class Expression implements Evaluable {

    @Override
    public abstract Value evaluate();
}