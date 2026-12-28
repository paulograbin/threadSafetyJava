package org.example;

public sealed interface LockCounter extends Counter permits LongAdderCounter, ReentrantLockCounter, SynchronizedCounter {
}
