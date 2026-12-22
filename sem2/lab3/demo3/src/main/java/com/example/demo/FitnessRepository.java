package com.example.demo;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class FitnessRepository {
    private List<FitnessClient> clientList = new ArrayList<>();

    public void addClient(FitnessClient client) {
        clientList.add(client);
    }

    public List<FitnessClient> getAllClients() {
        return clientList;
    }

    public void deleteClient(Long id) {
        clientList.removeIf(client -> client.getId().equals(id));
    }
}
