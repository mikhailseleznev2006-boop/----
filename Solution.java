import java.util.*;

public class Solution<T, K, V> {

    private T t;
    private K k;
    private V v;

    public Solution(T t, K k, V v) {
        this.t = t;
        this.k = k;
        this.v = v;
    }

    @SafeVarargs
    public static <T> ArrayList<T> newArrayList(T... elements) {
        ArrayList<T> list = new ArrayList<>();
        if (elements != null) {
            Collections.addAll(list, elements);
        }
        return list;
    }

    @SafeVarargs
    public static <T> HashSet<T> newHashSet(T... elements) {
        HashSet<T> set = new HashSet<>();
        if (elements != null) {
            Collections.addAll(set, elements);
        }
        return set;
    }

    public static <K, V> HashMap<K, V> newHashMap(K[] keys, V[] values) {
        if (keys == null || values == null) {
            throw new IllegalArgumentException("Keys and values must not be null");
        }
        if (keys.length != values.length) {
            throw new IllegalArgumentException("Keys and values arrays must have same length");
        }
        HashMap<K, V> map = new HashMap<>();
        for (int i = 0; i < keys.length; i++) {
            map.put(keys[i], values[i]);
        }
        return map;
    }

    // >>> ОБЯЗАТЕЛЬНЫЙ МЕТОД MAIN <<<
    public static void main(String[] args) {
        
        ArrayList<String> list = Solution.newArrayList("яблоко", "банан", "апельсин");
        System.out.println("Список: " + list);

        
        HashSet<Integer> set = Solution.newHashSet(10, 20, 30, 20);
        System.out.println("Множество: " + set);

        
        String[] keys = {"имя", "возраст", "город"};
        Object[] values = {"Анна", 25, "Москва"};
        HashMap<String, Object> map = Solution.newHashMap(keys, values);
        System.out.println("Словарь: " + map);

        
        Solution<String, Integer, Double> obj = new Solution<>("тест", 42, 3.14);
        System.out.println("Объект: " + obj);
    }

    @Override
    public String toString() {
        return "Solution{t=" + t + ", k=" + k + ", v=" + v + "}";
    }
}