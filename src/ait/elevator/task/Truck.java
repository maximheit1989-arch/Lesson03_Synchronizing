package ait.elevator.task;

import ait.elevator.model.Elevator;

public class Truck implements Runnable {
    private static final Object monitor = new Object();
    private final int nRaces;
    private final int capacity;
    private final Elevator elevator1;
    private final Elevator elevator2;

    public Truck(int nRaces, int capacity, Elevator elevator1, Elevator elevator2) {
        this.nRaces = nRaces;
        this.capacity = capacity;
        this.elevator1 = elevator1;
        this.elevator2 = elevator2;
    }

    @Override
    public void run() {
        for (int i = 0; i < nRaces; i++) {
            synchronized (monitor) {
                elevator1.add(capacity);
                elevator2.add(capacity);
            }
        }
    }
}
