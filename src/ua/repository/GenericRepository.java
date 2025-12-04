package ua.repository;

import java.util.*;

public class GenericRepository<T> {
    protected final Map<String, T> storage = new HashMap<>();
    private final IdentityExtractor<T> extractor;

    public GenericRepository(IdentityExtractor<T> extractor) {
        this.extractor = extractor;
    }

    public void add(T entity) {
        storage.put(extractor.extract(entity), entity);
    }

    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }
}