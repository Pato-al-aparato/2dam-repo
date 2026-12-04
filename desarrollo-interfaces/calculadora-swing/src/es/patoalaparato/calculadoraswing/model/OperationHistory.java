package es.patoalaparato.calculadoraswing.model;

import java.util.ArrayList;
import java.util.List;

/** Historial en memoria de las diez operaciones más recientes. */
public final class OperationHistory {
    private static final int LIMIT = 10;
    private final List<String> entries = new ArrayList<>();

    public void add(String entry) {
        entries.add(0, entry);
        if (entries.size() > LIMIT) {
            entries.remove(entries.size() - 1);
        }
    }

    public List<String> entries() {
        return List.copyOf(entries);
    }

    public void clear() {
        entries.clear();
    }
}
