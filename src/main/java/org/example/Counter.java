package org.example;

public sealed interface Counter permits CompareAndSwapCounter, LockCounter, LongAdderCounter, SimpleCounter, SynchronizedCounter {

    void increment();

    int get();

}
