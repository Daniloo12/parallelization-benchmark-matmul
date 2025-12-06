#!/usr/bin/env bash

SIZE=512
RUNS=5

echo "Sequential:"
java -jar code/java/target/task3-1.0-SNAPSHOT-jar-with-dependencies.jar \
    --size $SIZE --runs $RUNS --mode sequential

echo ""
echo "Executor:"
java -jar code/java/target/task3-1.0-SNAPSHOT-jar-with-dependencies.jar \
    --size $SIZE --runs $RUNS --mode executor --threads 8

echo ""
echo "Streams:"
java -jar code/java/target/task3-1.0-SNAPSHOT-jar-with-dependencies.jar \
    --size $SIZE --runs $RUNS --mode streams
