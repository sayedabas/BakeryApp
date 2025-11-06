package ca.sheridancollege.rohanisa.bakeryapp;

import java.util.Random;

public class Client {
    private String name;

    public Client(String name) {
        this.name = name;
    }

    public void breadReady() {
        System.out.println(name + " received his bread.");
    }

    public void doActivity() {
        String[] activities = {
            "cleaning the barn",
            "walking the animals",
            "churning butter",
            "washing his truck",
            "line dancing"
        };
        Random rand = new Random();
        System.out.println(name + " is " + activities[rand.nextInt(activities.length)] + ".");
    }

    public String getName() {
        return name;
    }
}
