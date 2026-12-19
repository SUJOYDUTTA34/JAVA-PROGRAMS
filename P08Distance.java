public class P08Distance {
    static class Distance {
        private int feet;
        private int inches;

        void setDistance(int feet, int inches) {
            this.feet = feet + inches / 12;
            this.inches = inches % 12;
        }

        Distance add(Distance other) {
            Distance total = new Distance();
            total.setDistance(this.feet + other.feet, this.inches + other.inches);
            return total;
        }

        public String toString() {
            return this.feet + " ft " + this.inches + " in";
        }
    }

    public static void main(String[] args) {
        Distance first = new Distance();
        Distance second = new Distance();
        first.setDistance(5, 8);
        second.setDistance(3, 9);
        System.out.println(first + " + " + second + " = " + first.add(second));
    }
}
