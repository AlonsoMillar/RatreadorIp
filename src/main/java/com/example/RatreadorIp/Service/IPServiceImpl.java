package com.example.RatreadorIp.Service;


import org.springframework.stereotype.Service;

@Service
public class IPServiceImpl implements IPService {

    @Override
    public void registrarIP(String ip) {
        System.out.println("IP registrada: " + ip);
        // Aquí puedes agregar guardado en BD más adelante
    }
}
