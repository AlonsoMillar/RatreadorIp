package com.example.RatreadorIp.Controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RatreadorIp.Service.IPService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class RegistroIPController {

    private final IPService ipService;

    public RegistroIPController(IPService ipService) {
        this.ipService = ipService;
    }

    @GetMapping("/registrar")
    public String registrarIP(HttpServletRequest request) {

        String ip = request.getHeader("X-Forwarded-For");

        if (ip == null) {
            ip = request.getRemoteAddr();
        }

        ipService.registrarIP(ip);

        return "Hola, gracias por abrirme. Tu IP ha sido registrada.";
    }
}