package com.example.springboot_exercicio.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {
    @Value("${app.message}") // injeção de valores
    private String appMessage;

    @Value("${ENV_DB_URL:NENHUMA}") // configuração de variável de ambiente
    private String dbEnvironmentVariable;

    @GetMapping("/")
    public String getAppMessage() {
        return appMessage;
    }

    @GetMapping("/envVariable") // mostrar a variável de ambiente
    public String getEnvironmentVariable() {
        return "A seguinte variável de ambiente foi passada: " + dbEnvironmentVariable;
    }
}
