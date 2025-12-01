package Threads;

public class ThreadExample3 {
    public static class MyRunnable implements Runnable {
        @Override
        public void run() {
            System.out.println("MyRunnable running");
            System.out.println("MyRunnable finished");
        }
    }

    public static void main(String[] args){
        MyRunnable myRunnable = new MyRunnable();
        myRunnable.run();
    }
}
