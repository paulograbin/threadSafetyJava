package org.example;

public sealed interface CompareAndSwapCounter extends Counter permits AtomicCounter, UnsafeCounter, VarHandleCounter {
}
