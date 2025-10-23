package school.sorokin.javacore.multithreading;

import java.util.concurrent.CountDownLatch;

public class MultithreadingSiteVisitor {

    private final SiteVisitCounter counter;
    private CountDownLatch latch;
    private long startTime;
    private long endTime;

    public MultithreadingSiteVisitor(SiteVisitCounter counter){
        this.counter = counter;
    }

    public void visitMultithread(int numOfThreads){
        latch = new CountDownLatch(numOfThreads);
        startTime = System.currentTimeMillis();
        for (int i = 0; i < numOfThreads; i++) {
            new Thread(() -> {
                try {
                    counter.incrementVisitCount();
                } finally {
                    latch.countDown();
                }
            }).start();
        }

    }

    public void waitUntilAllVisited() {
        if (latch != null) {
            try {
                latch.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Thread was interrupted while waiting", e);
            }
        }
        endTime = System.currentTimeMillis();
    }

    public double getTotalTimeOfHandling() {
        if (startTime == 0 || endTime == 0) {
            throw new IllegalStateException("Timing not available. Call visitMultithread() and waitUntilAllVisited() first.");
        }
        return (endTime - startTime) / 1000.0;
    }

    public int getTotalVisits() {
        return counter.getVisitCount();
    }

}
