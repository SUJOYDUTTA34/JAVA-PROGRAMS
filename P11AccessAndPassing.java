public class P11AccessAndPassing {
    static class Student {
        public String name;
        private int marks;
        public static final int MAX_MARKS = 100;

        public void setMarks(int marks) {
            if (marks >= 0 && marks <= MAX_MARKS) {
                this.marks = marks;
            }
        }

        public int getMarks() {
            return marks;
        }
    }

    static void changeNumber(int number) {
        number = 90;
        System.out.println("Number inside method: " + number);
    }

    static void changeStudent(Student student) {
        // Java passes a copy of the reference, so both references reach the same object.
        student.setMarks(90);
        student = new Student();
        student.name = "Ravi";  // Reassignment affects only this local reference.
    }

    public static void main(String[] args) {
        int number = 60;
        changeNumber(number);
        System.out.println("Number after method: " + number);

        final Student learner = new Student();
        learner.name = "Asha";
        learner.setMarks(60);
        System.out.println("Before: " + learner.name + " scored " + learner.getMarks());
        changeStudent(learner);
        System.out.println("After: " + learner.name + " scored " + learner.getMarks());
        System.out.println("Maximum marks: " + Student.MAX_MARKS);
        // The final variable learner cannot be reassigned. Its object can still change.
    }
}
