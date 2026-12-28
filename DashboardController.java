package com.dscam.controller;
import com.dscam.repository.ScanRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class DashboardController {
    private final ScanRepository repo;
    public DashboardController(ScanRepository repo) { this.repo = repo; }
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("scans", repo.findTop50ByOrderByCreatedAtDesc());
        return "dashboard";
    }
}
