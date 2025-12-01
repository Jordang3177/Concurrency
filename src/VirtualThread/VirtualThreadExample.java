package VirtualThread;

import java.util.concurrent.ThreadFactory;

public class VirtualThreadExample {
    public static void main(String[] args) {

        // Example 1: Create Runnable. Create and start Virtual Thread
        Runnable runnable = () -> {
            for(int i = 0; i < 10; i++) {
                System.out.println("Index: " + i);
            }
        };

        Thread vThread1 = Thread.startVirtualThread(runnable);
        try {
            vThread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Example 2: Create but do not start virtual thread
        ThreadFactory factory = Thread.ofVirtual().factory();
        Thread virtualThread = factory.newThread(runnable);

        virtualThread.start();

        try {
            virtualThread.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
