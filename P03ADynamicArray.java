import java.util.Scanner;

public class P03ADynamicArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the array size: ");
        if (!input.hasNextInt()) {
            System.out.println("Enter a whole number.");
            return;
        }
        int size = input.nextInt();
        if (size < 0) {
            System.out.println("Array size cannot be negative.");
            return;
        }

        int[] numbers = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter element " + i + ": ");
            if (!input.hasNextInt()) {
                System.out.println("An integer is required.");
                return;
            }
            numbers[i] = input.nextInt();
        }

        long sum = 0;
        System.out.print("Elements:");
        for (int number : numbers) {
            System.out.print(" " + number);
            sum += number;
        }
        System.out.println();
        System.out.println("Sum = " + sum);
    }
}
