package ca.sheridancollege.rohanisa.bakeryapp;

import java.util.Random;

public class Bakery extends Thread {
    private DeliveryPerson girl;
    private Random rand = new Random();

    public Bakery(DeliveryPerson girl) {
        this.girl = girl;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep((1 + rand.nextInt(10)) * 1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            girl.breadReady();
        }
    }
}
