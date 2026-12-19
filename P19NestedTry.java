public class P19NestedTry {
    static void demonstrate(int index, String divisor) {
        int[] values = {20, 40};
        System.out.println("Index = " + index + ", divisor = " + divisor);
        try {
            try {
                int result = values[index] / Integer.parseInt(divisor);
                System.out.println("Result = " + result);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: division by zero.");
            }
            System.out.println("Continuing in the outer try.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: array index out of range.");
        } catch (NumberFormatException e) {
            System.out.println("Outer catch: invalid integer.");
        } finally {
            System.out.println("Outer finally completed.");
        }
    }

    public static void main(String[] args) {
        demonstrate(0, "4");
        demonstrate(1, "0");
        demonstrate(3, "2");
        demonstrate(0, "abc");
    }
}
