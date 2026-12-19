public class P21ThreadPriorities {
    static class Worker extends Thread {
        Worker(String name, int priority) {
            super(name);
            setPriority(priority);
        }

        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println(getName() + " priority=" + getPriority() + " step=" + i);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Worker low = new Worker("Low", Thread.MIN_PRIORITY);
        Worker normal = new Worker("Normal", Thread.NORM_PRIORITY);
        Worker high = new Worker("High", Thread.MAX_PRIORITY);

        // Priorities are scheduling hints. The order can change between runs.
        low.start();
        normal.start();
        high.start();
        low.join();
        normal.join();
        high.join();
        System.out.println("All threads finished.");
    }
}
