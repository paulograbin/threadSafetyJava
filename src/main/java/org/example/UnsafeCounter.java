package org.example;

import sun.misc.Unsafe;

import java.lang.reflect.Field;

public final class UnsafeCounter implements CompareAndSwapCounter {

    private volatile int count = 0;
    private static Unsafe UNSAFE;
    private static long valueOffset;

    static {
        try {
            Field theUnsafe = Unsafe.class.getDeclaredField("theUnsafe");
            theUnsafe.setAccessible(true);
            UNSAFE = (Unsafe) theUnsafe.get(null);
            valueOffset = UNSAFE.objectFieldOffset(UnsafeCounter.class.getDeclaredField("count"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    @Override
    public void increment() {
        int current;

        do {
            current = UNSAFE.getIntVolatile(this, valueOffset);
        } while (!UNSAFE.compareAndSwapInt(this, valueOffset, current, current + 1));
    }


    @Override
    public int get() {
        return count;
    }
}
