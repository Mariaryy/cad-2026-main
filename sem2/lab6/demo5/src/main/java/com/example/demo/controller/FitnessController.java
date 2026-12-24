package com.example.demo.controller;

import com.example.demo.entity.ClientPriority;
import com.example.demo.entity.FitnessClient;
import com.example.demo.service.FitnessService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class FitnessController {

    private final FitnessService fitnessService;

    public FitnessController(FitnessService fitnessService) {
        this.fitnessService = fitnessService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("clients", fitnessService.getAllClients());
        model.addAttribute("plans", fitnessService.getAllPlans());
        model.addAttribute("priorities", ClientPriority.values());
        return "index";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/addClient")
    public String addClient(@ModelAttribute FitnessClient client) {
        fitnessService.addClient(client);
        return "redirect:/";
    }

    @PreAuthorize("hasRole('MODERATOR')")
    @GetMapping("/deleteClient/{id}")
    public String deleteClient(@PathVariable Long id) {
        fitnessService.deleteClient(id);
        return "redirect:/";
    }

    @PreAuthorize("hasRole('MODERATOR')")
    @PostMapping("/updatePayment/{id}")
    public String updatePayment(@PathVariable Long id, @RequestParam boolean paid) {
        fitnessService.updatePayment(id, paid);
        return "redirect:/";
    }

    @GetMapping("/api")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<List<FitnessClient>> getAllClientsApi() {
        return ResponseEntity.ok(fitnessService.getAllClients());
    }
}