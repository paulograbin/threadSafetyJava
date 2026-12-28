package org.example;

public sealed interface Counter permits CompareAndSwapCounter, LockCounter, SimpleCounter {

    void increment();

    int get();

}
