package com.dscam.controller;
import com.dscam.model.ScanRequest;
import com.dscam.service.ScamDetectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class ScanController {
    private final ScamDetectionService service;
    public ScanController(ScamDetectionService service) { this.service = service; }

    @GetMapping("/") public String home() { return "index"; }

    @PostMapping("/scan")
    public String scan(@ModelAttribute ScanRequest request, Model model) {
        try {
            model.addAttribute("result", service.scan(request));
            return "result";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
        } catch (Exception e) {
            model.addAttribute("error", "The check failed. Try pasting the text instead.");
        }
        return "index";
    }
}
