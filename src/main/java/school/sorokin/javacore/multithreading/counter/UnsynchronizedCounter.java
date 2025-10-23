package school.sorokin.javacore.multithreading.counter;

import school.sorokin.javacore.multithreading.SiteVisitCounter;

public class UnsynchronizedCounter implements SiteVisitCounter {

    private int count = 0;

    @Override
    public void incrementVisitCount() {
        count++;
    }

    @Override
    public int getVisitCount() {
        return count;
    }
}
