package com.example.docker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api-saludo")
public class SaludoController {

    @GetMapping("/saludo")
    public String saludo(){
        return "Hola mundo ";
    }
}
