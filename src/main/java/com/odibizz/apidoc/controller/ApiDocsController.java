package com.odibizz.apidoc.controller;

import com.odibizz.apidoc.service.ApiDocService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ApiDocsController {
    private final ApiDocService service;
    public ApiDocsController(ApiDocService service) { this.service = service; }

    @GetMapping("/api-docs")
    public String docs(Model model) {
        model.addAttribute("doc", service.collect());
        return "api-docs";
    }
}

