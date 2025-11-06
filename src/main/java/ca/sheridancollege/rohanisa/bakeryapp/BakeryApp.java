package ca.sheridancollege.rohanisa.bakeryapp;

public class BakeryApp {
    public static void main(String[] args) {
        Lily lily = new Lily();
        Client sayed = new Client("Sayed");
        Client sam = new Client("Sam");

        lily.registerClient(sayed);
        lily.registerClient(sam);

        Bakery bakery = new Bakery(lily);
        bakery.start();

        while (true) {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            for (Client c : lily.getClients()) {
                c.doActivity();
            }
        }
    }
}
