package org.example;

public final class SynchronizedCounter implements LockCounter{

    private int count = 0;


    @Override
    public synchronized void increment() {
        count++;
    }

    @Override
    public synchronized int get() {
        return count;
    }
}
