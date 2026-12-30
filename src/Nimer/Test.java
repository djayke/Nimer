package Nimer;

import Frontend.AST.Builder.ASTBuilder;
import Frontend.AST.AbstractSyntaxTree;
import Frontend.Antlr.TLexer;
import Frontend.Antlr.TParser;
import Runtime.Context.ExecutionContext;
import org.antlr.v4.runtime.ANTLRFileStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Test {
    public static void main(String[] args) throws Exception {
        TLexer lexer = new TLexer(new ANTLRFileStream(args[0]));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        TParser parser = new TParser(tokens);

        ParseTree tree = parser.parse();

        ASTBuilder builder = new ASTBuilder();
        AbstractSyntaxTree ast = builder.build(tree);

        ExecutionContext context = new ExecutionContext();

        ast.getRoot().execute(context);
    }
}