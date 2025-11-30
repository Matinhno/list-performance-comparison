package com.example.benchmark;

import java.util.ArrayList;
import java.util.LinkedList;

/**
 * Главный класс приложения для сравнения производительности коллекций.
 * <p>
 * Запускает серию тестов для {@link ArrayList} и {@link LinkedList},
 * замеряет время выполнения операций и выводит результаты в табличном виде.
 * </p>
 */
public class Main {

    /**
     * Количество итераций для каждого теста.
     * Значение 50 000 выбрано для наглядной демонстрации разницы в скорости.
     */
    private static final int ITERATIONS = 50_000;

    /**
     * Точка входа в программу.
     * Выполняет предварительный запуск кода (для точности замеров), запускает тесты производительности и форматирует вывод.
     *
     * @param args аргументы командной строки (не используются)
     */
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

        // --- Тесты добавления в конец ---
        testOperation("ArrayList", "add (end)", ITERATIONS,
                () -> tester.testAdd(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "add (end)", ITERATIONS,
                () -> tester.testAdd(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // --- Тесты добавления в начало ---
        testOperation("ArrayList", "add (start)", ITERATIONS,
                () -> tester.testAddToBegin(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "add (start)", ITERATIONS,
                () -> tester.testAddToBegin(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // --- Тесты получения из середины ---
        testOperation("ArrayList", "get (middle)", ITERATIONS,
                () -> tester.testGet(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "get (middle)", ITERATIONS,
                () -> tester.testGet(new LinkedList<>(), ITERATIONS));

        printSeparator();

        // --- Тесты удаления с начала ---
        testOperation("ArrayList", "remove (start)", ITERATIONS,
                () -> tester.testRemoveFromBegin(new ArrayList<>(), ITERATIONS));
        testOperation("LinkedList", "remove (start)", ITERATIONS,
                () -> tester.testRemoveFromBegin(new LinkedList<>(), ITERATIONS));

        printSeparator();
    }

    /**
     * Вспомогательный метод для запуска одного теста и вывода результата.
     *
     * @param type      название типа коллекции (например, "ArrayList")
     * @param operation название операции (например, "add (end)")
     * @param iter      количество итераций
     * @param action    функциональный интерфейс с кодом теста, который нужно замерить
     */
    private static void testOperation(String type, String operation, int iter, TimeSupplier action) {
        long time = action.getAsLong();
        BenchmarkResult result = new BenchmarkResult(type, operation, iter, time);
        System.out.println(result);
    }

    /**
     * Функциональный интерфейс для передачи методов тестирования.
     * Позволяет передавать методы {@link ListPerformanceTester} как параметры.
     */
    @FunctionalInterface
    interface TimeSupplier {
        /**
         * Выполняет операцию и возвращает время выполнения.
         * @return время в наносекундах
         */
        long getAsLong();
    }

    /**
     * Выводит заголовок таблицы в консоль.
     */
    private static void printHeader() {
        String line = "+--------------+-----------------+------------+--------------+";
        System.out.println(line);
        System.out.printf("| %-12s | %-15s | %-10s | %-12s |%n", "Collection", "Method", "Iterations", "Time");
        System.out.println(line);
    }

    /**
     * Выводит разделительную линию таблицы.
     */
    private static void printSeparator() {
        System.out.println("+--------------+-----------------+------------+--------------+");
    }
}