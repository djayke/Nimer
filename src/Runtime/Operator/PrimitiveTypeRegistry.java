package Runtime.Operator;

import Runtime.Operator.Template.BooleanTemplate;
import Runtime.Operator.Template.NumberTemplate;
import Runtime.Operator.Template.ObjectTemplate;
import Runtime.Operator.Template.StringTemplate;

import java.util.List;

public final class PrimitiveTypeRegistry {

    private PrimitiveTypeRegistry() {}

    private static final List<TypeTemplate> TEMPLATES = List.of(
            new NumberTemplate(),
            new StringTemplate(),
            new BooleanTemplate(),
            new ObjectTemplate()
    );

    public static TypeTemplateRegistry create() {
        return new TypeTemplateRegistry(TEMPLATES);
    }
}