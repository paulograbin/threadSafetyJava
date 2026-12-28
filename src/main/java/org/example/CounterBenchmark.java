package org.example;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Group;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.infra.Blackhole;

import java.util.concurrent.TimeUnit;

/**
 * Throughput benchmark for the Counter implementations under concurrent increment().
 *
 * Run with:  java -jar target/benchmarks.jar
 * Narrow it:  java -jar target/benchmarks.jar CounterBenchmark -p impl=Atomic,Lock -t 8
 */
@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Warmup(iterations = 5, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
@State(Scope.Benchmark)
public class CounterBenchmark {

    @Param({"Synchronized", "Lock", "Atomic", "Unsafe", "VarHandle", "LongAdder"})
    public String impl;

    private Counter counter;

    @Setup(Level.Iteration)
    public void setUp() {
        counter = switch (impl) {
            case "Synchronized" -> new SynchronizedCounter();
            case "Lock" -> new LockCounter();
            case "Atomic" -> new AtomicCounter();
            case "Unsafe" -> new UnsafeCounter();
            case "VarHandle" -> new VarHandleCounter();
            case "LongAdder" -> new LongAdderCounter();
            default -> throw new IllegalArgumentException("Unknown impl: " + impl);
        };
    }

    /**
     * Contended throughput: every measurement thread hammers the same counter.
     * Vary the thread count on the command line with -t (e.g. -t 1, -t 4, -t 16).
     */
    @Benchmark
    @Threads(8)
    public void increment(Blackhole bh) {
        counter.increment();
        bh.consume(counter);
    }


}
