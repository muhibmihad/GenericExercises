public class OMasyvas<T> {
    private T[] array;

    @SuppressWarnings("unchecked")
    public OMasyvas(int size) {
        array = (T[]) new Object[size];
    }

    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Index out of bounds");
        }
        array[index] = value;
    }

    public T get(int index) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Index out of bounds");
        }
        return array[index];
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < array.length; i++) {
            result.append(i).append("=>\"")
                    .append(array[i]).append("\"");

            if (i < array.length - 1) {
                result.append(", ");
            }
        }

        return result.append("]").toString();
    }
}