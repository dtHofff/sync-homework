package school.sorokin.javacore.multithreading.counter;

import school.sorokin.javacore.multithreading.SiteVisitCounter;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerCounter implements SiteVisitCounter {

    private final AtomicInteger count = new AtomicInteger(0);

    @Override
    public void incrementVisitCount() {
        count.incrementAndGet();
    }

    @Override
    public int getVisitCount() {
        return count.get();
    }
}
