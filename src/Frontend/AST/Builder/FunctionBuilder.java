
package Frontend.AST.Builder;

import Frontend.AST.Statement.Declaration.FunctionDeclaration;
import Frontend.AST.Statement.Statement;
import Frontend.Antlr.TBaseVisitor;
import Frontend.Antlr.TParser;
import Runtime.Value.Value;

import java.util.HashSet;
import java.util.List;

public final class FunctionBuilder extends TBaseVisitor<Statement> {

    private final StatementBuilder statementBuilder;

    public FunctionBuilder(StatementBuilder statementBuilder) {
        this.statementBuilder = statementBuilder;
    }

    @Override
    public Statement visitFunctionDeclaration(
            TParser.FunctionDeclarationContext ctx) {

        return new FunctionDeclaration(
                ctx.ID().getText(),
                extractParameters(ctx.parameters()),
                statementBuilder.buildBlock(ctx.block()),
                Value.Type.DYNAMIC
        );
    }

    private List<String> extractParameters(
            TParser.ParametersContext ctx) {

        if (ctx == null) {
            return List.of();
        }

        List<String> parameters = ctx.parameter().stream()
                .map(param -> param.ID().getText())
                .toList();

        if (parameters.size() != new HashSet<>(parameters).size()) {
            throw new IllegalArgumentException("Duplicate parameter");
        }

        return parameters;
    }
}
