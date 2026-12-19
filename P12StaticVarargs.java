public class P12StaticVarargs {
    static long sum(int... numbers) {
        long total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("No arguments: " + sum());
        System.out.println("Two arguments: " + sum(10, 20));
        System.out.println("Four arguments: " + sum(1, 2, 3, 4));
    }
}
