package com.bestdaemon.returntosirandora.interfaces;

public interface Listenable<T> {
    void addListener(T listener);
    void removeListener(T listener);
}
