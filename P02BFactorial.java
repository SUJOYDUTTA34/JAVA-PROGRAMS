import java.math.BigInteger;
import java.util.Scanner;

public class P02BFactorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        if (!input.hasNextInt()) {
            System.out.println("Please enter an integer.");
            return;
        }
        int n = input.nextInt();
        if (n < 0) {
            System.out.println("Factorial is undefined for negative integers.");
            return;
        }

        // Starting at 1 also gives the correct answer for 0!
        BigInteger factorial = BigInteger.ONE;
        for (long i = 2; i <= n; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }
        System.out.println(n + "! = " + factorial);
    }
}
