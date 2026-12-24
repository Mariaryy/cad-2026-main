package com.example.demo.config;

import com.example.demo.entity.MembershipPlan;
import com.example.demo.repository.MembershipPlanRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MembershipPlanRepository planRepository;

    public DataInitializer(MembershipPlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @Override
    public void run(String... args) {
        if (planRepository.count() == 0) {
            planRepository.save(new MembershipPlan(
                    "Месячный", new BigDecimal("3000"), 30, 12));
            planRepository.save(new MembershipPlan(
                    "Годовой", new BigDecimal("25000"), 365, null));
            planRepository.save(new MembershipPlan(
                    "Безлимит", new BigDecimal("5000"), 30, null));
            System.out.println("Справочник тарифов заполнен");
        }
    }
}