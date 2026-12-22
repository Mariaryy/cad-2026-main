package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FitnessService {
    private final FitnessRepository fitnessRepository;

    @Autowired
    public FitnessService(FitnessRepository fitnessRepository) {
        this.fitnessRepository = fitnessRepository;
    }

    public void addClient(FitnessClient client) {
        fitnessRepository.addClient(client);
    }

    public List<FitnessClient> getAllClients() {
        return fitnessRepository.getAllClients();
    }

    public void deleteClient(Long id) {
        fitnessRepository.deleteClient(id);
    }
}
