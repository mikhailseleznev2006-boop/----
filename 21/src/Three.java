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
            throw new IndexOutOfBoundsException(
                "Index " + index + " out of bounds (size: " + data.length + ")"
            );
        }
        return data[index];
    }

    public int length() {
        return data.length;
    }
}

public class Three {
    public static void main(String[] args) {
        GenericArray<String> arr = new GenericArray<>("apple", "banana", "orange");
        System.out.println(arr.get(1)); // banana
    }
}