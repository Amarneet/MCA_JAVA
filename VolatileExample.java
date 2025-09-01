package variable;

public class VolatileExample {
    private static volatile boolean running = true;

    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            while (running) {
                // wait until running becomes false
            }
            System.out.println("Thread stopped.");
        });

        thread.start();

        try {
            Thread.sleep(1000); // allow thread to run
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        running = false; // change visible to all threads due to 'volatile'
        System.out.println("Main thread set running to false.");
    }
}
