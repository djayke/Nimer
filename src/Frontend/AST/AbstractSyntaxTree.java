package Frontend.AST;

import Frontend.AST.Statement.Statement;

public final class AbstractSyntaxTree {

    private final Statement root;

    public AbstractSyntaxTree(Statement root) {
        this.root = root;
    }

    public Statement getRoot() {
        return root;
    }
}