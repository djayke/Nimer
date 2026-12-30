package Interpreter;

import Frontend.AST.Builder.ASTBuilder;
import Frontend.AST.Statement.Statement;
import Frontend.Antlr.TLexer;
import Frontend.Antlr.TParser;
import Runtime.Context.ExecutionContext;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

public class Interpreter {
    public static void main(String[] args) throws Exception {
            TLexer lexer = new TLexer( CharStreams.fromFileName(args[0]) );
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            TParser parser = new TParser(tokens);

            ParseTree tree = parser.parse();

            ASTBuilder builder = new ASTBuilder();
            Statement ast = builder.build(tree);
            ExecutionContext context = new ExecutionContext();
            ast.execute(context);
        }
    }

