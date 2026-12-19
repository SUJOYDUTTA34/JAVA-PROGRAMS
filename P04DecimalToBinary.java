import java.util.Scanner;

public class P04DecimalToBinary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a decimal integer: ");
        if (!input.hasNextInt()) {
            System.out.println("Please enter a valid integer.");
            return;
        }
        int number = input.nextInt();
        long magnitude = Math.abs((long) number);
        StringBuilder bits = new StringBuilder();

        // Division produces the least significant bit first.
        do {
            bits.append(magnitude % 2);
            magnitude /= 2;
        } while (magnitude > 0);

        if (number < 0) {
            bits.append('-');
        }
        System.out.println("Binary = " + bits.reverse());
    }
}
