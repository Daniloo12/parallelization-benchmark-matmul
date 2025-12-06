package org.task3;

import java.util.concurrent.ExecutionException;

public class Main {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        int size = 512;
        int runs = 5;
        String mode = "sequential";
        int threads = Runtime.getRuntime().availableProcessors();

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--size":
                    size = Integer.parseInt(args[++i]);
                    break;
                case "--runs":
                    runs = Integer.parseInt(args[++i]);
                    break;
                case "--mode":
                    mode = args[++i];
                    break;
                case "--threads":
                    threads = Integer.parseInt(args[++i]);
                    break;
                default:
                    break;
            }
        }

        Benchmark bench = new Benchmark();

        double[][] A = bench.randomMatrix(size, size);
        double[][] B = bench.randomMatrix(size, size);

        System.out.println("Size: " + size + "x" + size);
        System.out.println("Runs: " + runs);
        System.out.println("Mode: " + mode);
        if (mode.equals("executor")) {
            System.out.println("Threads: " + threads);
        }

        double medianTime;

        switch (mode) {
            case "sequential":
                medianTime = bench.timeSequential(A, B, runs);
                System.out.println("Median time (sequential): " + medianTime + " s");
                break;

            case "executor":
                medianTime = bench.timeExecutor(A, B, runs, threads);
                System.out.println("Median time (executor): " + medianTime + " s");
                break;

            case "streams":
                medianTime = bench.timeStreams(A, B, runs);
                System.out.println("Median time (streams): " + medianTime + " s");
                break;

            default:
                System.out.println("Unknown mode: " + mode);
                return;
        }
    }
}
