Code based on article https://foojay.io/today/thread-safe-counter-in-java-a-comprehensive-guide/

# Running the benchmarks

The counters are benchmarked with [JMH](https://github.com/openjdk/jmh). Build the
self-contained runnable jar first, then run it:

```bash
./mvnw clean package              # produces target/benchmarks.jar
java -jar target/benchmarks.jar   # full suite: all 7 counters, 8 threads
```

Common variations:

```bash
# Sweep thread counts to see how each counter scales under contention
java -jar target/benchmarks.jar -t 1
java -jar target/benchmarks.jar -t 16

# Run only selected implementations
java -jar target/benchmarks.jar -p impl=Atomic,Lock,LongAdder

# Quick pass while iterating (fewer forks/iterations)
java -jar target/benchmarks.jar -f 1 -wi 3 -i 3

# Attach a profiler (e.g. GC allocation)
java -jar target/benchmarks.jar -prof gc

# List every available option
java -jar target/benchmarks.jar -h
```

Valid `impl` values: `Simple`, `Synchronized`, `Lock`, `Atomic`, `Unsafe`,
`VarHandle`, `LongAdder`.

> **Note:** `Simple` posts the highest throughput only because it does no
> synchronization and loses updates under contention — it is the (incorrect)
> baseline, not the winner.
