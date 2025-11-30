package com.example.benchmark;

import java.util.ArrayList;
import java.util.LinkedList;

public class Main {

    private static final int ITERATIONS = 50_000;

    public static void main(String[] args) {
        ListPerformanceTester tester = new ListPerformanceTester();

        System.out.println("Прогрев JVM (Warm-up)...");
        // Реальный прогрев: просто вызываем методы, чтобы JIT-компилятор сработал
        for (int i = 0; i < 500; i++) {
            tester.testAdd(new ArrayList<>(), 100);
            tester.testAdd(new LinkedList<>(), 100);
        }

        System.out.println("Запуск тестов производительности...");
        printHeader();

        // --- ADD END ---
        testOperation("ArrayList", "add (end)", ITERATIONS,
                () -> tester.testAdd(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "add (end)", ITERATIONS,
                () -> tester.testAdd(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // --- ADD START (Самая большая разница!) ---
        testOperation("ArrayList", "add (start)", ITERATIONS,
                () -> tester.testAddToBegin(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "add (start)", ITERATIONS,
                () -> tester.testAddToBegin(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // --- GET MIDDLE ---
        testOperation("ArrayList", "get (middle)", ITERATIONS,
                () -> tester.testGet(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "get (middle)", ITERATIONS,
                () -> tester.testGet(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // --- REMOVE START ---
        testOperation("ArrayList", "remove (start)", ITERATIONS,
                () -> tester.testRemoveFromBegin(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "remove (start)", ITERATIONS,
                () -> tester.testRemoveFromBegin(new LinkedList<>(), ITERATIONS));

        printSeparator();
    }

    private static void testOperation(String type, String operation, int iter, TimeSupplier action) {
        long time = action.getAsLong();
        BenchmarkResult result = new BenchmarkResult(type, operation, iter, time);
        System.out.println(result);
    }

    @FunctionalInterface
    interface TimeSupplier {
        long getAsLong();
    }

    private static void printHeader() {
        String line = "+--------------+-----------------+------------+--------------+";
        System.out.println(line);
        System.out.printf("| %-12s | %-15s | %-10s | %-12s |%n", "Collection", "Method", "Iterations", "Time");
        System.out.println(line);
    }

    private static void printSeparator() {
        System.out.println("+--------------+-----------------+------------+--------------+");
    }
}