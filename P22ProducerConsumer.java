public class P22ProducerConsumer {
    // Exactly one item fits in this shared buffer.
    static class Buffer {
        private int item;
        private boolean full;

        synchronized void put(int value) throws InterruptedException {
            while (full) {
                wait();
            }
            item = value;
            full = true;
            System.out.println("Produced: " + item);
            notifyAll();
        }

        synchronized int take() throws InterruptedException {
            while (!full) {
                wait();
            }
            full = false;
            System.out.println("Consumed: " + item);
            notifyAll();
            return item;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Buffer buffer = new Buffer();
        final int count = 5;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= count; i++) {
                    buffer.put(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                int sum = 0;
                for (int i = 1; i <= count; i++) {
                    sum += buffer.take();
                }
                System.out.println("Sum of consumed items = " + sum);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();
        producer.start();
        producer.join();
        consumer.join();
    }
}
