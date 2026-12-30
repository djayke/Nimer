package Nimer;

import Frontend.AST.Builder.ASTBuilder;
import Frontend.AST.AbstractSyntaxTree;
import Frontend.Antlr.TLexer;
import Frontend.Antlr.TParser;
import Runtime.Context.ExecutionContext;
import Runtime.Context.ExecutionResult;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

public class Test {
    public static void main(String[] args) throws Exception {
        TLexer lexer = new TLexer( CharStreams.fromFileName(args[0]) );
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        TParser parser = new TParser(tokens);

        ParseTree tree = parser.parse();

        ASTBuilder builder = new ASTBuilder();
        AbstractSyntaxTree ast = builder.build(tree);

        ExecutionContext context = new ExecutionContext();
        ExecutionResult result = ast.getRoot().execute(context);
        if (result.getType() != ExecutionResult.Type.NORMAL) {
            throw new IllegalStateException(
                    "Unexpected control flow at global scope: "
                            + result.getType()
            );
        }


    }


}