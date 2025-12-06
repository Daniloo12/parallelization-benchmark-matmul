# BD Task 3 — Parallelization Benchmark of Matrix Multiplication

This folder contains my work for Task 3 of the Big Data course. The objective is to benchmark different parallel approaches to dense matrix multiplication in Java. The task focuses on using thread pools, parallel streams, and basic synchronization mechanisms. A sequential implementation is used as the baseline for comparison.

## Project structure

```
bd-task3/
├─ code/
│  └─ java/
│      ├─ pom.xml
│      └─ src/main/java/org/task3/
│             ├─ Main.java
│             ├─ Benchmark.java
│             ├─ MatrixMultiplier.java
│             ├─ ExecutorMatrixMultiplier.java
│             └─ StreamMatrixMultiplier.java
├─ paper/
│  └─ paper.tex
├─ scripts/
│  └─ run_all.sh
└─ README.md
```

## How to run the benchmarks

The code is written in Java and built with Maven.

### Build

```
cd code/java
mvn -q -DskipTests package
```

### Run a single benchmark

```
java -jar target/task3-1.0-SNAPSHOT-jar-with-dependencies.jar \
    --size 512 --runs 5 --mode executor
```

Available modes:

- `sequential`
- `executor`
- `streams`

### Run all experiments

A small helper script is included:

```
./scripts/run_all.sh
```

Results can be copied into the LaTeX report.

## Notes

Each approach uses simple dense matrices stored as double arrays. The benchmarks measure wall-clock execution time using several repetitions and report the median. The implementations are intentionally minimal to keep the comparison fair.

## Report

The final report is written in LaTeX and placed in:

```
paper/paper.tex
```

After compiling, the PDF is named:

```
BD_Task3_DanielLopezCorreas.pdf
```
