package com.example.demo;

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
        List<FitnessClient> clients = fitnessService.getAllClients();
        for (FitnessClient client : clients) {
            if (client.getId().equals(id)) {
                client.setPaid(paid);
                break;
            }
        }
        return "redirect:/";
    }
}