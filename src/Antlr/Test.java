package Antlr;

import AST.Expression.Expression;
import AST.Interface.Evaluable;
import AST.AbstractSyntaxTree;
import AST.Interface.ExecutionContext;
import org.antlr.v4.runtime.ANTLRFileStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Test {
    public static void main(String[] args) throws Exception {
        TLexer lexer = new TLexer(new ANTLRFileStream(args[0]));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        TParser parser = new TParser(tokens);

        ParseTree tree = parser.parse();

        AbstractSyntaxTree visitor = new AbstractSyntaxTree();
        Expression program = visitor.visit(tree);

        if (!(program instanceof Evaluable evaluatable)) {
            throw new IllegalStateException("Program is not evaluatable");
        }

        ExecutionContext context = new ExecutionContext();
        evaluatable.evaluate(context);
    }
}