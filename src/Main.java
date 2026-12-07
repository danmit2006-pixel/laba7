import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Тест структуры MyQueue<T> ===");
        MyQueue<String> stringQueue = new MyQueue<>();
        stringQueue.enqueue("Пациент А");
        stringQueue.enqueue("Пациент Б");
        System.out.println("Извлечено: " + stringQueue.dequeue());

        MyQueue<Integer> intQueue = new MyQueue<>();
        intQueue.enqueue(101);
        intQueue.enqueue(102);
        System.out.println("Извлечено: " + intQueue.dequeue());

        // Тест unchecked-исключения
        try {
            MyQueue<Double> emptyQueue = new MyQueue<>();
            emptyQueue.dequeue();
        } catch (QueueEmptyException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
        }

        System.out.println("\n=== 2. Тест утилиты findIndex ===");
        List<String> names = new ArrayList<>();
        names.add("Иванов");
        names.add("Петров");
        names.add("Сидоров");
        int index = GenericUtils.findIndex(names, "Петров");
        System.out.println("Индекс 'Петров': " + index);

        System.out.println("\n=== 3. Тест класса Pair<A, B> ===");
        Pair<String, Integer> patient = Pair.of("Иванов И.И.", 45);
        System.out.println("Пациент: " + patient);

        System.out.println("\n=== 4. Тест метода с Wildcard (PECS) ===");
        List<Integer> numbers = List.of(10, 20, 30);
        System.out.print("Список чисел: ");
        GenericUtils.printList(numbers); // Работает благодаря wildcard
    }
}