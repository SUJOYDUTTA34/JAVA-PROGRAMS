import java.util.Scanner;

public class P05PrimeNumber {
    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        // Only test divisors up to the square root of n.
        for (int divisor = 2; (long) divisor * divisor <= n; divisor++) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        if (!input.hasNextInt()) {
            System.out.println("Please enter a valid integer.");
            return;
        }
        int n = input.nextInt();
        System.out.println(n + (isPrime(n) ? " is prime." : " is not prime."));
    }
}
