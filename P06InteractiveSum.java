import java.util.Scanner;

// Example: java P06InteractiveSum 3
// Type the three integers at the keyboard.
public class P06InteractiveSum {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java P06InteractiveSum <count>");
            return;
        }
        int count;
        try {
            count = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("The count must be an integer.");
            return;
        }
        if (count < 0) {
            System.out.println("The count cannot be negative.");
            return;
        }

        Scanner input = new Scanner(System.in);
        long sum = 0;
        for (int i = 0; i < count; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            if (!input.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                return;
            }
            sum += input.nextInt();
        }
        System.out.println("Sum = " + sum);
    }
}
