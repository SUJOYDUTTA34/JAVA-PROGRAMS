public class P13BoxingUnboxing {
    public static void main(String[] args) {
        int number = 42;
        Integer boxed = Integer.valueOf(number);
        int unboxed = boxed.intValue();
        System.out.println("Boxing: " + boxed);
        System.out.println("Unboxing: " + unboxed);

        Integer automaticBox = number;
        int automaticUnbox = automaticBox;
        System.out.println("Autoboxing: " + automaticBox);
        System.out.println("Auto-unboxing: " + automaticUnbox);
    }
}
