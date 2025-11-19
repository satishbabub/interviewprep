package main.java.com.algo.lru;

import java.util.Optional;

public interface Cache <K,V>{
    boolean put(K key, V value);
    Optional<V> get(K key);
    int size();
    void clear();
    boolean isEmpty();
}
