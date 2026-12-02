package scdLab;

class SharedBuffer {

    private int data;
    private boolean available = false;

    // Producer adds data
    public synchronized void produce(int value) {

        while (available) {

            try {
                System.out.println("Buffer full. Producer waiting...");
                wait();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        data = value;
        available = true;

        System.out.println("Produced: " + value);

        // Wake up waiting thread
        notifyAll();
    }

    // Consumer removes data
    public synchronized void consume() {

        while (!available) {

            try {
                System.out.println("Buffer empty. Consumer waiting...");
                wait();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("Consumed: " + data);

        available = false;

        // Wake up waiting thread
        notifyAll();
    }
}

public class ProducerConsumer {

    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();

        Thread producer = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                buffer.produce(i);
            }

        }, "Producer");

        Thread consumer = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                buffer.consume();
            }

        }, "Consumer");

        producer.start();
        consumer.start();

        try {

            producer.join();
            consumer.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        System.out.println("Producer-Consumer task completed.");
    }
}
