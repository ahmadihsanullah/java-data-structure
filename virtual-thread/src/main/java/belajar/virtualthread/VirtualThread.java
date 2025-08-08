package belajar.virtualthread;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.time.Duration;

@SpringBootApplication
public class VirtualThread {

    public static void main(String[] args) throws IOException {
        for (int i = 0; i < 100; i++) {
            Thread thread = Thread.ofVirtual().name("ahmad-"+i).unstarted(() -> {
                try {
                    Thread.sleep(Duration.ofSeconds(2));
                    System.out.println("Hello " + Thread.currentThread() + "!");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
            thread.start();
        }

        System.in.read();
    }
}
