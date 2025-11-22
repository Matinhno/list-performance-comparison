package com.example.benchmark;

/**
 * Класс для хранения результата одного теста.
 * Хранит информацию о том, какой список тестировали, какую операцию выполняли
 * и сколько времени это заняло.
 *
 * @author Матвеев Антон
 * @version 1.0
 */
public class BenchmarkResult {

    /** Тип списка (ArrayList или LinkedList). */
    private final String listType;

    /** Название операции (например, add или get). */
    private final String operation;

    /** Сколько раз выполнялась операция. */
    private final int iterations;

    /** Время выполнения в наносекундах. */
    private final long timeInNanos;

    /**
     * Конструктор для создания результата.
     *
     * @param listType    имя списка
     * @param operation   имя операции
     * @param iterations  количество повторений
     * @param timeInNanos время в наносекундах
     */
    public BenchmarkResult(String listType, String operation, int iterations, long timeInNanos) {
        this.listType = listType;
        this.operation = operation;
        this.iterations = iterations;
        this.timeInNanos = timeInNanos;
    }

    public String getListType() { return listType; }
    public String getOperation() { return operation; }
    public int getIterations() { return iterations; }
    public long getTimeInNanos() { return timeInNanos; }

    /**
     * Преобразует результат в строку для вывода в таблицу.
     * Переводит время из наносекунд в миллисекунды.
     *
     * @return строка для консоли
     */
    @Override
    public String toString() {
        double timeInMs = timeInNanos / 1_000_000.0;
        return String.format("| %-12s | %-15s | %-10d | %10.4f ms |",
                listType, operation, iterations, timeInMs);
    }
}