package AST.SymbolTable;

import java.util.ArrayList;
import java.util.List;

public final class Parameter {

    private final List<String> parameters = new ArrayList<>();

    public void add(String param) {
        parameters.add(param);
    }

    public String get(int index) {
        return parameters.get(index);
    }

    public int size() {
        return parameters.size();
    }

    public List<String> getAll() {
        return List.copyOf(parameters);
    }
}