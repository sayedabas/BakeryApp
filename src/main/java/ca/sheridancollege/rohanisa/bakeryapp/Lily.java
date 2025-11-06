package ca.sheridancollege.rohanisa.bakeryapp;

import java.util.ArrayList;
import java.util.List;

public class Lily implements DeliveryPerson {
    private List<Client> clients = new ArrayList<>();
    private int nextIndex = 0;

    public void registerClient(Client c) {
        clients.add(c);
    }

    @Override
    public void breadReady() {
        if (clients.isEmpty()) return;
        Client c = clients.get(nextIndex);
        System.out.println("Lily delivered bread to " + c.getName());
        c.breadReady();
        nextIndex = (nextIndex + 1) % clients.size();
    }

    public List<Client> getClients() {
        return clients;
    }
}
