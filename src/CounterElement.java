import java.util.LinkedHashMap;
import java.util.Map;

public class CounterElement {
    public static <T> Map<T, Integer> countElements(T[] elements) {
        if (elements == null || elements.length == 0) {
            return new LinkedHashMap<>();
        }

        Map<T, Integer> countMap = new LinkedHashMap<>();

        for (T element : elements) {
            countMap.put(element, countMap.getOrDefault(element, 0) + 1);
        }

        return countMap;
    }

    public static void main(String[] args) {

        System.out.println("Тест");
        Integer[] numbers = {1, 2, 3, 2, 1, 1, 4, 5, 1};
        Map<Integer, Integer> result = CounterElement.countElements(numbers);
        System.out.println("Результат: " + result);
    }
}