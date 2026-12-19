public class P09DistanceClone {
    static class Distance implements Cloneable {
        private int feet;
        private int inches;

        Distance(int feet, int inches) {
            this.feet = feet + inches / 12;
            this.inches = inches % 12;
        }

        @Override
        public Distance clone() throws CloneNotSupportedException {
            return (Distance) super.clone();
        }

        public String toString() {
            return feet + " ft " + inches + " in";
        }
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        Distance first = new Distance(5, 8);
        Distance second = first;         // Both variables refer to one object.
        Distance third = first.clone();  // An independent copy.

        System.out.println("first == second: " + (first == second));
        System.out.println("first == third: " + (first == third));
        second.feet++;
        System.out.println("After adding one foot through second:");
        System.out.println("First:  " + first);
        System.out.println("Second: " + second);
        System.out.println("Third:  " + third);
    }
}
