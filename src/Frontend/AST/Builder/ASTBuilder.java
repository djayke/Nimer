package Frontend.AST.Builder;

import Frontend.AST.Statement.Statement;
import Frontend.Antlr.TBaseVisitor;
import org.antlr.v4.runtime.tree.ParseTree;


public class ASTBuilder extends TBaseVisitor<Statement> {

    //TODO: ADD IMPORT

    private final StatementBuilder statements = new StatementBuilder();

    public Statement build(ParseTree tree) {
        return statements.visit(tree);
    }
}