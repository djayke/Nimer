package Semantic;

import Runtime.Operator.Template.BooleanTemplate;
import Runtime.Operator.Template.NumberTemplate;
import Runtime.Operator.Template.StringTemplate;
import Runtime.Operator.TypeTemplateRegistry;

import java.util.List;

public final class PrimitiveTypeRegistry {

    private PrimitiveTypeRegistry() {}

    public static TypeTemplateRegistry create() {
        return new TypeTemplateRegistry(
                List.of(
                        new NumberTemplate(),
                        new StringTemplate(),
                        new BooleanTemplate()
                )
        );
    }
}