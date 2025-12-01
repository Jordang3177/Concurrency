package Threads;

public class ThreadExample9 {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            while(true) {
                sleep(1000);
                System.out.println("Running");
            }
        };

        Thread thread = new Thread(runnable);
        //This makes it so that when the main function has finished executing it will kill the remaining thread so exit the program.
        //Daemon threads stop in an undefined state.
        thread.setDaemon(true);
        thread.start();
        sleep(3100);
    }

    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
