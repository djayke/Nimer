package Runtime.Value;

import java.util.Objects;

public final class MemberReference {

    private final Obj instance;
    private final String property;

    public MemberReference(Obj instance, String property) {
        this.instance = Objects.requireNonNull(instance);
        this.property = Objects.requireNonNull(property);
    }

    public Obj getInstance() {
        return instance;
    }

    public String getProperty() {
        return property;
    }
}