package org.task3;

public class MatrixMultiplier {

    public static double[][] multiply(double[][] A, double[][] B) {
        int n = A.length;
        int m = B[0].length;
        int k = A[0].length;

        double[][] C = new double[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                double sum = 0.0;
                for (int t = 0; t < k; t++) {
                    sum += A[i][t] * B[t][j];
                }
                C[i][j] = sum;
            }
        }

        return C;
    }
}
