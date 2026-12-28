Code based on article https://foojay.io/today/thread-safe-counter-in-java-a-comprehensive-guide/

| Benchmark                  | (impl)       | Mode  | Cnt | Score       | Error       | Error % | Units  |
|----------------------------|--------------|-------|-----|-------------|-------------|---------|--------|
| CounterBenchmark.increment | Synchronized | thrpt | 24  | 169758.371  | ± 11960.924 | ±7.0%   | ops/ms |
| CounterBenchmark.increment | Lock         | thrpt | 24  | 120361.942  | ± 3937.469  | ±3.3%   | ops/ms |
| CounterBenchmark.increment | Atomic       | thrpt | 24  | 31998.312   | ± 4836.457  | ±15.1%  | ops/ms |
| CounterBenchmark.increment | Unsafe       | thrpt | 24  | 4984.584    | ± 738.152   | ±14.8%  | ops/ms |
| CounterBenchmark.increment | VarHandle    | thrpt | 24  | 36113.109   | ± 3674.010  | ±10.2%  | ops/ms |
| CounterBenchmark.increment | LongAdder    | thrpt | 24  | 1972431.190 | ± 85532.986 | ±4.3%   | ops/ms |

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
