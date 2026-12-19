public class P10MethodOverloading {
    static void show(int value) {
        System.out.println("show(int): " + value);
    }

    static void show(double value) {
        System.out.println("show(double): " + value);
    }

    public static void main(String[] args) {
        byte small = 12;
        float fraction = 3.5f;

        show(100);       // Exact int match
        show(small);     // byte widens to int
        show(fraction);  // float widens to double
        show(2.75);      // Exact double match
    }
}
