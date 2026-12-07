import java.util.List;

public class GenericUtils {

    // Утилита варианта: поиск индекса элемента
    public static <T> int findIndex(List<T> list, T target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    // Метод с wildcard (PECS: Producer Extends)
    public static void printList(List<? extends Object> list) {
        for (Object item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }
}
