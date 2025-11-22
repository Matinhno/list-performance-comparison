package com.example.benchmark;

import java.util.List;

/**
 * Класс, в котором находятся методы для тестирования списков.
 * Тут мы замеряем время выполнения операций add, get и remove.
 *
 * @author Матвеев Антон
 * @version 1.0
 */
public class ListPerformanceTester {

    /**
     * Добавляет элементы в конец списка.
     * Обычно это быстрая операция для обоих списков.
     *
     * @param list       список для теста
     * @param iterations сколько элементов добавить
     * @return время в наносекундах
     */
    public long testAdd(List<Integer> list, int iterations) {
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            list.add(i);
        }
        long end = System.nanoTime();
        return end - start;
    }

    /**
     * Добавляет элементы в начало списка (индекс 0).
     * Для ArrayList это медленно (нужен сдвиг), для LinkedList - быстро.
     *
     * @param list       список для теста
     * @param iterations сколько раз добавить
     * @return время выполнения
     */
    public long testAddToBegin(List<Integer> list, int iterations) {
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            list.add(0, i);
        }
        long end = System.nanoTime();
        return end - start;
    }

    /**
     * Получает элемент из середины списка.
     * ArrayList делает это мгновенно, LinkedList - долго перебирает элементы.
     *
     * @param list       список
     * @param iterations сколько раз вызвать get
     * @return время выполнения
     */
    public long testGet(List<Integer> list, int iterations) {
        // Сначала заполняем список, чтобы было что получать
        fillListIfEmpty(list, iterations);

        int index = list.size() / 2; // Берем элемент посередине
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            list.get(index);
        }
        long end = System.nanoTime();
        return end - start;
    }

    /**
     * Удаляет элементы из начала списка.
     *
     * @param list       список
     * @param iterations сколько раз удалить
     * @return время выполнения
     */
    public long testRemoveFromBegin(List<Integer> list, int iterations) {
        // Заполняем список перед удалением
        fillListIfEmpty(list, iterations);

        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            if (!list.isEmpty()) {
                list.remove(0);
            }
        }
        long end = System.nanoTime();
        return end - start;
    }

    /**
     * Метод заполняет список, если он пустой.
     * Нужен для тестов get и remove.
     */
    private void fillListIfEmpty(List<Integer> list, int count) {
        if (list.size() < count) {
            for (int i = 0; i < count - list.size() + 100; i++) {
                list.add(i);
            }
        }
    }
}