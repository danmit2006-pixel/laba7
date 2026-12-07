import java.util.LinkedList;
import java.util.List;

public class MyQueue<T> {
    private final List<T> elements = new LinkedList<>();

    public void enqueue(T item) {
        elements.add(item);
    }

    public T dequeue() {
        if (elements.isEmpty()) {
            throw new QueueEmptyException("Очередь пуста! Невозможно извлечь элемент.");
        }
        return elements.removeFirst();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }
}