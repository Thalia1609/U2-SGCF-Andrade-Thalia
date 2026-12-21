package com.uteq.sgcf.controller;

import com.uteq.sgcf.service.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/** Vista administrativa: genera dinámicamente una tabla HTML con Thymeleaf. */
@Controller
public class ClienteWebController {

    private final ClienteService service;

    public ClienteWebController(ClienteService service) {
        this.service = service;
    }

    @GetMapping("/clientes")
    public String listar(Model model) {
        model.addAttribute("clientes", service.listar());
        return "clientes";   // templates/clientes.html
    }
}
