package com.example.benchmark;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для проверки класса ListPerformanceTester.
 * Тут мы проверяем не скорость (для этого мало итераций), а то,
 * что методы вообще работают правильно: добавляют, находят и удаляют элементы.
 *
 * @author Матвеев Антон
 * @version 1.0
 */
class ListPerformanceTesterTest {

    /** Класс с методами, которые будем тестировать. */
    private ListPerformanceTester tester;

    /**
     * Количество повторений для тестов.
     * Берем мало (100), так как здесь нам важна логика, а не нагрузка на процессор.
     */
    private final int ITERATIONS = 100;

    /**
     * Этот метод запускается перед каждым тестом.
     * Он создает новый объект tester, чтобы тесты не мешали друг другу.
     */
    @BeforeEach
    void setUp() {
        tester = new ListPerformanceTester();
    }

    /**
     * Проверка метода добавления (add).
     * Проверяем, что после выполнения размер списка стал равен 100
     * и время выполнения не отрицательное.
     */
    @Test
    void testAddArrayList() {
        List<Integer> list = new ArrayList<>();
        long time = tester.testAdd(list, ITERATIONS);

        assertEquals(ITERATIONS, list.size(), "Размер списка должен стать 100");
        assertTrue(time >= 0, "Время не может быть меньше 0");
    }

    /**
     * Проверка добавления в начало списка.
     * Если мы добавляем числа 0, 1, 2... всегда в начало (индекс 0),
     * то порядок должен перевернуться. Последнее добавленное число должно быть первым.
     */
    @Test
    void testAddToBeginLinkedList() {
        List<Integer> list = new LinkedList<>();
        long time = tester.testAddToBegin(list, ITERATIONS);

        assertEquals(ITERATIONS, list.size());

        // Проверяем, что последнее число (99) встало на первое место (индекс 0)
        assertEquals(ITERATIONS - 1, list.get(0));
        assertTrue(time >= 0);
    }

    /**
     * Проверка метода получения элемента (get).
     * Важно проверить: если передать пустой список, метод должен сам его заполнить,
     * а не упасть с ошибкой.
     */
    @Test
    void testGetOperation() {
        List<Integer> list = new ArrayList<>();
        // Метод внутри сам заполнит список, если он пустой
        long time = tester.testGet(list, ITERATIONS);

        assertTrue(list.size() >= ITERATIONS, "Список должен был заполниться автоматически");
        assertTrue(time >= 0);
    }

    /**
     * Проверка удаления (remove).
     * Сначала заполняем список, потом удаляем элементы и проверяем,
     * что список стал пустым.
     */
    @Test
    void testRemoveOperation() {
        List<Integer> list = new ArrayList<>();
        // Сначала заполняем список вручную
        for(int i = 0; i < ITERATIONS; i++) {
            list.add(i);
        }

        long time = tester.testRemoveFromBegin(list, ITERATIONS);

        assertEquals(0, list.size(), "После удаления список должен быть пустым");
        assertTrue(time >= 0);
    }
}