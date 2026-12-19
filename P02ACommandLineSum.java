import java.math.BigInteger;

// Example: java P02ACommandLineSum 12 25 -7
public class P02ACommandLineSum {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java P02ACommandLineSum <integer> [more integers]");
            return;
        }

        BigInteger sum = BigInteger.ZERO;
        for (String argument : args) {
            try {
                sum = sum.add(new BigInteger(argument));
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer: " + argument);
                return;
            }
        }
        System.out.println("Sum = " + sum);
    }
}
