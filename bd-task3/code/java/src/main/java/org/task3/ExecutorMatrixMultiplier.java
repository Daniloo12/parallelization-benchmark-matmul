package org.task3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ExecutorMatrixMultiplier {

    private final int numThreads;

    public ExecutorMatrixMultiplier(int numThreads) {
        this.numThreads = numThreads;
    }

    public double[][] multiply(double[][] A, double[][] B) throws InterruptedException, ExecutionException {
        int n = A.length;
        int m = B[0].length;
        int k = A[0].length;

        double[][] C = new double[n][m];

        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        List<Future<?>> futures = new ArrayList<>();

        int rowsPerTask = Math.max(1, n / numThreads);
        int start = 0;

        while (start < n) {
            int end = Math.min(n, start + rowsPerTask);
            final int rowStart = start;
            final int rowEnd = end;

            Future<?> f = executor.submit(() -> {
                for (int i = rowStart; i < rowEnd; i++) {
                    for (int j = 0; j < m; j++) {
                        double sum = 0.0;
                        for (int t = 0; t < k; t++) {
                            sum += A[i][t] * B[t][j];
                        }
                        C[i][j] = sum;
                    }
                }
            });

            futures.add(f);
            start = end;
        }

        for (Future<?> f : futures) {
            f.get();
        }

        executor.shutdown();

        return C;
    }
}
