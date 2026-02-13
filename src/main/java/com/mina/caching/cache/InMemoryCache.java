package com.mina.caching.cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryCache<K, V> implements Cache<K, V> {

    private static final InMemoryCache<?, ?> INSTANCE = new InMemoryCache<>();
    private final Map<K, V> storage = new ConcurrentHashMap<>();

    private InMemoryCache() {}

    @SuppressWarnings("unchecked")
    public static <K, V> InMemoryCache<K, V> getInstance() {
        return (InMemoryCache<K, V>) INSTANCE;
    }

    @Override
    public V get(K key) {
        return storage.get(key);
    }

    @Override
    public void put(K key, V value) {
        storage.put(key, value);
    }

    @Override
    public boolean contains(K key) {
        return storage.containsKey(key);
    }

    @Override
    public void invalidate(K key) {
        storage.remove(key);
    }

    @Override
    public void clear() {
        storage.clear();
    }
}
