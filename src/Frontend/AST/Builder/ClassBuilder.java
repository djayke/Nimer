
package Frontend.AST.Builder;

import Frontend.AST.Statement.Declaration.ClassDeclaration;
import Frontend.AST.Statement.Statement;
import Frontend.Antlr.TBaseVisitor;
import Frontend.Antlr.TParser;
import Runtime.Function.Method;
import Runtime.Value.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;

public final class ClassBuilder extends TBaseVisitor<Statement> {

    private final StatementBuilder statementBuilder;

    public ClassBuilder(StatementBuilder statementBuilder) {
        this.statementBuilder = statementBuilder;
    }

    @Override
    public Statement visitClassDeclaration(
            TParser.ClassDeclarationContext ctx) {

        List<Method> constructors = new ArrayList<>();
        List<Statement> properties = new ArrayList<>();
        List<Method> methods = new ArrayList<>();

        for (TParser.ClassMemberContext member : ctx.classMember()) {

            if (member.functionDeclaration() != null) {
                methods.add(buildMethod(member.functionDeclaration()));

            } else if (member.constructorDeclaration() != null) {
                constructors.add(buildConstructor(member.constructorDeclaration()));

            } else {
                properties.add(visit(member));
            }
        }

        return new ClassDeclaration(
                ctx.ID(0).getText(),
                ctx.ID().size() > 1 ? ctx.ID(1).getText() : null,
                properties,
                methods,
                constructors
        );
    }


    @Override
    public Statement visitClassMember(TParser.ClassMemberContext ctx) {
        return statementBuilder.visit(ctx.getChild(0));
    }

    private Method buildConstructor(
            TParser.ConstructorDeclarationContext ctx) {

        return new Method(
                ctx.ID().getText(),
                extractParameters(ctx.parameters()),
                statementBuilder.buildBlock(ctx.block()),
                Value.Type.VOID
        );
    }

    private Method buildMethod(
            TParser.FunctionDeclarationContext ctx) {

        return new Method(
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
