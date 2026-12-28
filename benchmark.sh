#!/usr/bin/env bash
#
# Run the counter benchmarks with a thread count matched to this machine.
#
# By default it uses the number of logical CPUs this Mac reports, so the
# counters contend across every available core without wild oversubscription.
# Override with THREADS, and forward any extra args to the JMH runner:
#
#   ./benchmark.sh                                  # one thread per logical CPU
#   THREADS=4 ./benchmark.sh                         # force 4 threads
#   ./benchmark.sh -p impl=Atomic,VarHandle,LongAdder
#   ./benchmark.sh -f 1                              # quicker, single fork
#
set -euo pipefail

cd "$(dirname "$0")"

JAR="target/benchmarks.jar"

# Detect logical CPUs: sysctl on macOS, nproc elsewhere, fallback to 8.
if [[ -z "${THREADS:-}" ]]; then
    if command -v sysctl >/dev/null 2>&1; then
        THREADS="$(sysctl -n hw.logicalcpu)"
    elif command -v nproc >/dev/null 2>&1; then
        THREADS="$(nproc)"
    else
        THREADS=8
    fi
fi

# Build the shaded benchmark jar if it is missing or any source is newer.
if [[ ! -f "$JAR" ]] || [[ -n "$(find src pom.xml -newer "$JAR" 2>/dev/null)" ]]; then
    echo "Building $JAR ..."
    ./mvnw -q clean package
fi

echo "Running benchmarks with $THREADS threads ..."
exec java -jar "$JAR" -t "$THREADS" "$@"
