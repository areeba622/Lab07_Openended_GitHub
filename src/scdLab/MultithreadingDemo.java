package scdLab;

class CalculationThread extends Thread {

    private volatile boolean running = true;

    public void run() {

        System.out.println("Calculation Thread Started");

        int number = 1;

        while (running) {

            System.out.println("Calculating: " + number);

            number++;

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Calculation Thread Interrupted");
                break;
            }
        }

        System.out.println("Calculation Thread Stopped");
    }

    // Safe replacement for deprecated stop()
    public void requestStop() {
        running = false;
        interrupt();
    }
}

class LoggingThread extends Thread {

    public void run() {

        System.out.println("Logging Thread Started");

        for (int i = 1; i <= 5; i++) {

            System.out.println("Logging data: " + i);

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("Logging Thread Interrupted");
                break;
            }
        }

        System.out.println("Logging Thread Finished");
    }
}

public class MultithreadingDemo {

    public static void main(String[] args) {

        CalculationThread calculation = new CalculationThread();
        LoggingThread logging = new LoggingThread();

        // start() begins execution of both threads
        calculation.start();
        logging.start();

        try {

            // Main thread waits for logging to finish
            logging.join();

            // Request calculation thread to stop safely
            calculation.requestStop();

            // Wait until calculation thread finishes
            calculation.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted");
        }

        System.out.println("All threads completed.");
    }
}
