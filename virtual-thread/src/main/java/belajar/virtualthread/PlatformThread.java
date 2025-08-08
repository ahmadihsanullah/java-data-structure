package belajar.virtualthread;

import java.time.Duration;

public class PlatformThread {

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            Thread thread = Thread.ofPlatform().name("ahmad-"+i).daemon(false).unstarted(() -> {
               try {
                   Thread.sleep(Duration.ofSeconds(2));
                   System.out.println("Hello " + Thread.currentThread() + "!");
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
            });
            thread.start();
        }
    }
}
