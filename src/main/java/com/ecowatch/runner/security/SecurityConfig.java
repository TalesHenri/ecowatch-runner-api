package com.ecowatch.runner.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean //cria objeto que Spring usa para decidir regra
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { //intercepta requisições
        http
                .csrf(csrf -> csrf.disable()) //desliga csrf para facilitar mvp via Postman
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/imports/kml").permitAll() //libera apenas esse endpoint
                        .requestMatchers(HttpMethod.GET, "/actuator/health").permitAll() //libera o health check (monitoramento)
                        .anyRequest().authenticated() //todo resto exige autenticação
                )
                .httpBasic(Customizer.withDefaults()); //ativa login basico para nao quebrar enquanto JWT não entra

        return http.build();
    }
}
