package com.example.demo.service;

import com.example.demo.entity.ClientHistory;
import com.example.demo.entity.FitnessClient;
import com.example.demo.entity.MembershipPlan;
import com.example.demo.repository.ClientHistoryRepository;
import com.example.demo.repository.FitnessRepository;
import com.example.demo.repository.MembershipPlanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FitnessService {

    private final FitnessRepository fitnessRepository;
    private final ClientHistoryRepository historyRepository;
    private final MembershipPlanRepository membershipPlanRepository;

    public FitnessService(FitnessRepository fitnessRepository,
                          ClientHistoryRepository historyRepository,
                          MembershipPlanRepository membershipPlanRepository) {
        this.fitnessRepository = fitnessRepository;
        this.historyRepository = historyRepository;
        this.membershipPlanRepository = membershipPlanRepository;
    }

    public List<FitnessClient> getAllClients() {
        return fitnessRepository.findAll();
    }

    public List<MembershipPlan> getAllPlans() {
        return membershipPlanRepository.findAll();
    }

    @Transactional
    public void addClient(FitnessClient client) {
        fitnessRepository.save(client);
    }

    @Transactional
    public void deleteClient(Long id) {
        fitnessRepository.deleteById(id);
    }

    @Transactional
    public void updatePayment(Long id, boolean paid) {
        FitnessClient client = fitnessRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Клиент не найден: " + id));

        String oldState = client.isPaid() ? "Оплачен" : "Не оплачен";
        client.setPaid(paid);
        fitnessRepository.save(client);

        String newState = paid ? "Оплачен" : "Не оплачен";
        historyRepository.save(new ClientHistory(client, oldState, newState));
    }
}