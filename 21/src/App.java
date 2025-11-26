import java.util.*;

public class App {


    public static <T> List<T> arrayToList(T[] array) {
        if (array == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(array));
    }

    public static List<Integer> intArrayToList(int[] array) {
        List<Integer> list = new ArrayList<>();
        for (int value : array) {
            list.add(value); 
        }
        return list;
    }

    public static void main(String[] args) {
        
        String[] strings = {"Привет", "мир", "Java"};
        List<String> stringList = arrayToList(strings);

    
        Integer[] numbers = {42, -7, 100};
        List<Integer> numberList = arrayToList(numbers);

        
        int[] primitives = {1, 2, 3, 4, 5};
        List<Integer> intList = intArrayToList(primitives);

        System.out.println("Строки: " + stringList);
        System.out.println("Числа (Integer[]): " + numberList);
        System.out.println("Примитивы (int[]): " + intList);
    }
}