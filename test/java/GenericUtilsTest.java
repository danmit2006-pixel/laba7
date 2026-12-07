import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GenericUtilsTests {

    // Перехват консольного вывода (как в вашем примере)
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        // Перенаправляем System.out в буфер перед каждым тестом
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        // Возвращаем стандартный поток вывода и очищаем буфер
        System.setOut(originalOut);
        outContent.reset();
    }

    // ==========================================================
    // ТЕСТ 1: Очередь работает по принципу FIFO
    // ==========================================================
    @Test
    void testQueueFIFO() {
        MyQueue<String> queue = new MyQueue<>();
        queue.enqueue("Первый");
        queue.enqueue("Второй");
        queue.enqueue("Третий");

        assertEquals("Первый", queue.dequeue(), "Первый добавленный должен выйти первым");
        assertEquals("Второй", queue.dequeue(), "Второй добавленный должен выйти вторым");
        assertFalse(queue.isEmpty(), "После двух извлечений очередь не пуста");
        assertEquals("Третий", queue.dequeue(), "Третий добавленный должен выйти третьим");
        assertTrue(queue.isEmpty(), "После трёх извлечений очередь пуста");
    }

    // ==========================================================
    // ТЕСТ 2: Извлечение из пустой очереди бросает QueueEmptyException
    // ==========================================================
    @Test
    void testQueueEmptyThrowsException() {
        MyQueue<Double> emptyQueue = new MyQueue<>();

        QueueEmptyException exception = assertThrows(
                QueueEmptyException.class,
                () -> emptyQueue.dequeue(),
                "Пустая очередь должна бросать QueueEmptyException"
        );
        assertEquals("Очередь пуста! Невозможно извлечь элемент.", exception.getMessage());
    }

    // ==========================================================
    // ТЕСТ 3: Утилита findIndex — существующий и отсутствующий элементы
    // ==========================================================
    @Test
    void testFindIndex() {
        List<String> names = new ArrayList<>(Arrays.asList("Иванов", "Петров", "Сидоров"));

        assertEquals(1, GenericUtils.findIndex(names, "Петров"), "Индекс 'Петров' = 1");
        assertEquals(0, GenericUtils.findIndex(names, "Иванов"), "Индекс 'Иванов' = 0");
        assertEquals(2, GenericUtils.findIndex(names, "Сидоров"), "Индекс 'Сидоров' = 2");
        assertEquals(-1, GenericUtils.findIndex(names, "Кузнецов"), "Отсутствующий элемент -> -1");

        // Проверка на другом типе (Integer)
        List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30));
        assertEquals(1, GenericUtils.findIndex(numbers, 20), "Индекс 20 в Integer-списке = 1");
        assertEquals(-1, GenericUtils.findIndex(numbers, 99), "99 отсутствует -> -1");
    }

    // ==========================================================
    // ТЕСТ 4: Класс Pair — фабричный метод, геттеры, toString
    // ==========================================================
    @Test
    void testPairCreationAndGetters() {
        Pair<String, Integer> pair = Pair.of("Иванов И.И.", 45);

        assertEquals("Иванов И.И.", pair.getFirst(), "getFirst() возвращает первый элемент");
        assertEquals(45, pair.getSecond(), "getSecond() возвращает второй элемент");
        assertEquals("(Иванов И.И., 45)", pair.toString(), "toString() в формате (first, second)");

        // Проверка с другим набором типов
        Pair<Double, Boolean> pair2 = Pair.of(3.14, true);
        assertEquals(3.14, pair2.getFirst());
        assertTrue(pair2.getSecond());
    }

    // ==========================================================
    // ТЕСТ 5: Wildcard-метод printList — проверка консольного вывода
    // ==========================================================
    @Test
    void testPrintListWildcardOutput() {
        List<Integer> ints = List.of(1, 2, 3);
        List<String> strings = List.of("A", "B", "C");
        List<Object> empty = new ArrayList<>();

        // Метод печатает элементы и перевод строки после каждого списка
        GenericUtils.printList(ints);
        GenericUtils.printList(strings);
        GenericUtils.printList(empty);

        String output = outContent.toString(StandardCharsets.UTF_8);

        // Проверяем, что элементы выведены через пробел
        assertTrue(output.contains("1 2 3"), "Список чисел должен выводиться как '1 2 3'");
        assertTrue(output.contains("A B C"), "Список строк должен выводиться как 'A B C'");
        // Проверяем, что после каждого списка есть перевод строки (3 вызова -> 3 '\n')
        long newLines = output.chars().filter(ch -> ch == '\n').count();
        assertEquals(3, newLines, "Должно быть 3 перевода строки (по одному на каждый список)");
    }
}
