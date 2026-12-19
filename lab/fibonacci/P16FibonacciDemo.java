package lab.fibonacci;

import java.math.BigInteger;
import java.util.Scanner;

// From the project folder: javac lab/fibonacci/*.java
// Run: java lab.fibonacci.P16FibonacciDemo
public class P16FibonacciDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        if (!input.hasNextInt()) {
            System.out.println("Please enter an integer.");
            return;
        }
        int count = input.nextInt();
        if (count < 0) {
            System.out.println("The term count cannot be negative.");
            return;
        }
        System.out.print("Fibonacci series:");
        for (BigInteger term : P16Fibonacci.generate(count)) {
            System.out.print(" " + term);
        }
        System.out.println();
    }
}
