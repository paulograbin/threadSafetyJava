package org.example;

import java.util.concurrent.atomic.LongAdder;

public final class LongAdderCounter implements LockCounter {

    private final LongAdder counter = new LongAdder();

    @Override
    public void increment() {
        counter.increment();
    }

    @Override
    public int get() {
        return counter.intValue();
    }
}
