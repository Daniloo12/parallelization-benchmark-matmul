package org.task3;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ExecutionException;

public class Benchmark {

    private final Random rng = new Random(42);

    public double[][] randomMatrix(int n, int m) {
        double[][] A = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                A[i][j] = rng.nextDouble();
            }
        }
        return A;
    }

    private double median(double[] xs) {
        double[] c = Arrays.copyOf(xs, xs.length);
        Arrays.sort(c);
        int n = c.length;
        if (n % 2 == 1) return c[n / 2];
        return 0.5 * (c[n / 2 - 1] + c[n / 2]);
    }

    public double timeSequential(double[][] A, double[][] B, int runs) {
        double[] times = new double[runs];

        for (int r = 0; r < runs; r++) {
            long t0 = System.nanoTime();
            MatrixMultiplier.multiply(A, B);
            long t1 = System.nanoTime();
            times[r] = (t1 - t0) / 1e9;
        }

        return median(times);
    }

    public double timeExecutor(double[][] A, double[][] B, int runs, int threads)
            throws ExecutionException, InterruptedException {

        ExecutorMatrixMultiplier mul = new ExecutorMatrixMultiplier(threads);
        double[] times = new double[runs];

        for (int r = 0; r < runs; r++) {
            long t0 = System.nanoTime();
            mul.multiply(A, B);
            long t1 = System.nanoTime();
            times[r] = (t1 - t0) / 1e9;
        }

        return median(times);
    }

    public double timeStreams(double[][] A, double[][] B, int runs) {
        StreamMatrixMultiplier mul = new StreamMatrixMultiplier();
        double[] times = new double[runs];

        for (int r = 0; r < runs; r++) {
            long t0 = System.nanoTime();
            mul.multiply(A, B);
            long t1 = System.nanoTime();
            times[r] = (t1 - t0) / 1e9;
        }

        return median(times);
    }
}
