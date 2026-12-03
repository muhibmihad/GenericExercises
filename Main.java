public class Main {
    public static void main(String[] args) {
        try {
            OMasyvas<String> array = new OMasyvas<>(3);

            array.set(0, "value1");
            array.set(1, "value2");
            array.set(2, "value3");

            System.out.println(array);
            System.out.println(array.get(1));

            array.get(5);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}