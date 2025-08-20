package com.example.springboot_exercicio.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import lombok.Getter;
import lombok.Setter;

@Configuration //indica um arquivo de configuração
@ConfigurationProperties("spring.datasource") // mapear as propriedades de um arquivo de configuração
@Getter // anotação que cria métodos GET no momento da compilação
@Setter // anotação que cria métodos SET no momento da compilação
public class DBConfiguration {

    private String driverClassName;
    private String url;
    private String username;
    private String password;

    @Profile("dev") // definir as propriedades de configuração
    @Bean // mostrar conteúdo sendo mapeado na subida do sistema
    public String testDatabaseConnection() {
        System.out.println("DB connection for DEV - H2");
        System.out.println(driverClassName);
        System.out.println(url);
        return "DB connection to H2_TEST - Test Instance";
    }

    @Profile("prod")
    @Bean
    public String productionDatabaseConnection() {
        System.out.println("DB connection for Production - MYSQL");
        System.out.println(driverClassName);
        System.out.println(url);
        return "DB connection to MYSQL_PROD - Production Instance";
    }
}
