class GenericArray<T> {
    private T[] data;

    @SuppressWarnings("unchecked")
    public GenericArray(T... elements) {
        this.data = (T[]) new Object[elements.length];
        for (int i = 0; i < elements.length; i++) {
            this.data[i] = elements[i];
        }
    }

    public T get(int index) {
        if (index < 0 || index >= data.length) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + data.length);
        }
        return data[index];
    }

    public void set(int index, T value) {
        if (index < 0 || index >= data.length) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + data.length);
        }
        data[index] = value;
    }

    public int length() {
        return data.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < data.length; i++) {
            sb.append(data[i]);
            if (i < data.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

public class apsp {
    public static void main(String[] args) {
        GenericArray<Integer> intArray = new GenericArray<>(1, 2, 3, 4, 5);
        System.out.println("intArray: " + intArray);

        GenericArray<String> strArray = new GenericArray<>("Hello", "World");
        System.out.println("strArray: " + strArray);

        GenericArray<Long> longArray = new GenericArray<>(10L, 20L, 30L);
        System.out.println("longArray: " + longArray);

        System.out.println("Первый элемент intArray: " + intArray.get(0));
        intArray.set(0, 100);
        System.out.println("После изменения: " + intArray);
    }
}