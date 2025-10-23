package school.sorokin.javacore.multithreading;

import school.sorokin.javacore.multithreading.counter.*;

public class Main {

    public static final int NUM_OF_THREADS = 10000;

    public static void main(String[] args) {
        System.out.println("Multithreading site visitor started (atomic)");
        MultithreadingSiteVisitor atomic = new MultithreadingSiteVisitor(new AtomicIntegerCounter());
        atomic.visitMultithread(NUM_OF_THREADS);
        atomic.waitUntilAllVisited();
        System.out.println("Total visits : " + atomic.getTotalVisits());
        System.out.println("Time of handling : " + atomic.getTotalTimeOfHandling() + " seconds");
        System.out.println();

        System.out.println("Multithreading site visitor started (reentrant lock)");
        MultithreadingSiteVisitor reentrant = new MultithreadingSiteVisitor(new ReentrantLockCounter());
        reentrant.visitMultithread(NUM_OF_THREADS);
        reentrant.waitUntilAllVisited();
        System.out.println("Total visits : " + reentrant.getTotalVisits());
        System.out.println("Time of handling : " + reentrant.getTotalTimeOfHandling() + " seconds");
        System.out.println();

        System.out.println("Multithreading site visitor started (synchronized block)");
        MultithreadingSiteVisitor sync = new MultithreadingSiteVisitor(new SynchronizedBlockCounter());
        sync.visitMultithread(NUM_OF_THREADS);
        sync.waitUntilAllVisited();
        System.out.println("Total visits : " + sync.getTotalVisits());
        System.out.println("Time of handling : " + sync.getTotalTimeOfHandling() + " seconds");
        System.out.println();

        System.out.println("Multithreading site visitor started (unsynchronized)");
        MultithreadingSiteVisitor unsync = new MultithreadingSiteVisitor(new UnsynchronizedCounter());
        unsync.visitMultithread(NUM_OF_THREADS);
        unsync.waitUntilAllVisited();
        System.out.println("Total visits : " + unsync.getTotalVisits());
        System.out.println("Time of handling : " + unsync.getTotalTimeOfHandling() + " seconds");
        System.out.println();

        System.out.println("Multithreading site visitor started (volatile)");
        MultithreadingSiteVisitor vol = new MultithreadingSiteVisitor(new VolatileCounter());
        vol.visitMultithread(NUM_OF_THREADS);
        vol.waitUntilAllVisited();
        System.out.println("Total visits : " + vol.getTotalVisits());
        System.out.println("Time of handling : " + vol.getTotalTimeOfHandling() + " seconds");



    }
}
