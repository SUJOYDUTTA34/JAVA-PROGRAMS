import java.util.Scanner;

public class P18DivideByZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two integers a and b: ");
        try {
            int a = input.nextInt();
            int b = input.nextInt();
            System.out.println("a / b = " + ((long) a / b));
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Please enter two valid integers.");
        }
    }
}
