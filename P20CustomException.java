import java.util.Scanner;

public class P20CustomException {
    static class InvalidMarksException extends Exception {
        private static final long serialVersionUID = 1L;

        InvalidMarksException(int marks) {
            super("Marks must be between 0 and 100. Received " + marks + ".");
        }
    }

    static void checkMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException(marks);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter marks: ");
        if (!input.hasNextInt()) {
            System.out.println("Please enter an integer.");
            return;
        }
        try {
            int marks = input.nextInt();
            checkMarks(marks);
            System.out.println("Valid marks: " + marks);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}
