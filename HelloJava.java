public class HelloJava {
    public static void main(String[] args) {
        String javaVersion = System.getProperty("java.version");
        System.out.println("Java is up and running!");
        System.out.println("Active JDK Version: " + javaVersion);
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum += i;
        }
        System.out.println("Sum of numbers 1 to 5: " + sum);
    }
}