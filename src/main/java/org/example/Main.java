package org.example;

import com.example.benchmark.BenchmarkResult;
import com.example.benchmark.ListPerformanceTester;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Главный класс. Запускает тесты и выводит таблицу с результатами.
 *
 * @author Матвеев Антон
 * @version 1.0
 */
public class Main {

    /** Количество операций в каждом тесте. */
    private static final int ITERATIONS = 50_000;

    public static void main(String[] args) {
        ListPerformanceTester tester = new ListPerformanceTester();
        List<BenchmarkResult> results = new ArrayList<>();

        // Прогревочный запуск (не обязательно выводить, просто чтобы JVM разогналась)
        results.add(runTests(tester, new ArrayList<>(), "ArrayList", ITERATIONS));
        results.add(runTests(tester, new ArrayList<>(), "ArrayList", ITERATIONS));

        System.out.println("Запуск тестов производительности...");
        printHeader();

        // Замеряем добавление в конец
        testOperation("ArrayList", "add (end)", ITERATIONS,
                () -> tester.testAdd(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "add (end)", ITERATIONS,
                () -> tester.testAdd(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // Замеряем добавление в начало
        testOperation("ArrayList", "add (start)", ITERATIONS,
                () -> tester.testAddToBegin(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "add (start)", ITERATIONS,
                () -> tester.testAddToBegin(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // Замеряем получение из середины
        testOperation("ArrayList", "get (middle)", ITERATIONS,
                () -> tester.testGet(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "get (middle)", ITERATIONS,
                () -> tester.testGet(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // Замеряем удаление с начала
        testOperation("ArrayList", "remove (start)", ITERATIONS,
                () -> tester.testRemoveFromBegin(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "remove (start)", ITERATIONS,
                () -> tester.testRemoveFromBegin(new LinkedList<>(), ITERATIONS));

        printSeparator();
    }

    /**
     * Запускает переданный тест и выводит результат.
     *
     * @param type      какой список (имя)
     * @param operation какая операция
     * @param iter      сколько повторений
     * @param action    код, который нужно замерить (лямбда)
     */
    private static void testOperation(String type, String operation, int iter, TimeSupplier action) {
        long time = action.getAsLong();
        BenchmarkResult result = new BenchmarkResult(type, operation, iter, time);
        System.out.println(result);
    }

    /**
     * Заглушка для примера.
     */
    private static BenchmarkResult runTests(ListPerformanceTester tester, List<Integer> list, String name, int iter) {
        return null;
    }

    /**
     * Интерфейс, чтобы можно было передавать методы как параметры.
     */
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