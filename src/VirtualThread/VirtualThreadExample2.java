package VirtualThread;

import java.util.*;

public class VirtualThreadExample2 {
    public static void main(String[] args) {
        List<Thread> virtualThreads = new ArrayList<>();

        int virtualThreadCount = 1000000;

        for(int i = 0; i < virtualThreadCount; i++) {
            int virtualThreadIndex = i;
            Thread virtualThread = Thread.startVirtualThread(() -> {
                int result = 1;
                for(int j = 0; j < 10; j++) {
                    result *= (j + 1);
                }
                System.out.println("Result[" + virtualThreadIndex + "]: " + result);
            });

            virtualThreads.add(virtualThread);
        }

        for(int i = 0; i < virtualThreads.size(); i++) {
            try {
                virtualThreads.get(i).join();
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
