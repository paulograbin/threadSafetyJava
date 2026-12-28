package org.example;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;

public final class VarHandleCounter implements CompareAndSwapCounter {

    private volatile int value = 0;
    private static final VarHandle VALUE;

    static {
        try {
            VALUE = MethodHandles.lookup().findVarHandle(VarHandleCounter.class, "value", int.class);
        } catch (ReflectiveOperationException e) {
            throw new Error(e);
        }
    }

    @Override
    public void increment() {
        VALUE.getAndAdd(this, 1);
    }

    @Override
    public synchronized int get() {
        return value;
    }
}
