package org.example;

public sealed interface Counter permits AtomicCounter, LockCounter, LongAdderCounter, SimpleCounter, SynchronizedCounter, UnsafeCounter, VarHandleCounter {

    void increment();

    int get();

}
