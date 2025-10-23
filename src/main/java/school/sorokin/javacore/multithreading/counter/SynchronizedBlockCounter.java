package school.sorokin.javacore.multithreading.counter;

import school.sorokin.javacore.multithreading.SiteVisitCounter;

public class SynchronizedBlockCounter implements SiteVisitCounter {

    private Integer count = 0;
    private final Object lock = new Object();

    @Override
    public void incrementVisitCount() {
        synchronized (lock) {
            count++;
        }
    }

    @Override
    public int getVisitCount() {
        synchronized (lock) {
            return count;
        }
    }
}
