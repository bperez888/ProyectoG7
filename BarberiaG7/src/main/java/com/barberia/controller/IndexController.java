package com.barberia.controller;

import com.barberia.service.ServicioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class IndexController {

    private final ServicioService servicioService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("servicios", servicioService.getServicios(true));
        return "index";
    }
}
