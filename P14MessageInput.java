import java.util.Scanner;

// Compile both files: javac P14MessageInput.java P14MessageDisplay.java
public class P14MessageInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a message: ");
        String message = input.nextLine();
        P14MessageDisplay.display(message);
    }
}
