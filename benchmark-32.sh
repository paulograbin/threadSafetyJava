#!/usr/bin/env bash
#
# Run the counter benchmarks under high contention (32 threads).
#
# Any extra arguments are forwarded to the JMH runner, e.g.:
#   ./benchmark-32.sh -p impl=Atomic,VarHandle,LongAdder
#   ./benchmark-32.sh -f 1          # quicker, single fork
#
set -euo pipefail

cd "$(dirname "$0")"

JAR="target/benchmarks.jar"

# Build the shaded benchmark jar if it is missing or any source is newer.
if [[ ! -f "$JAR" ]] || [[ -n "$(find src pom.xml -newer "$JAR" 2>/dev/null)" ]]; then
    echo "Building $JAR ..."
    ./mvnw -q clean package
fi

echo "Running benchmarks with 32 threads ..."
exec java -jar "$JAR" -t 32 "$@"
