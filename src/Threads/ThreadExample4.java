package Threads;

public class ThreadExample4 {
    public static void main(String[] args) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Runnable Running");
                System.out.println("Runnable Finished");
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();
    }
}
