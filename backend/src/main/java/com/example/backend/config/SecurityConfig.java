/*** 
 * Questa classe gestisce la sicurezza delle API REST, proteggendo le risorse
 * tramite JWT e definendo chiaramente quali endpoint sono pubblici e quali richiedono autenticazione.
 * 
 * Scopo principale:
 * -Definire quali endpoint dell'API sono pubblici e quali richiedono l'autenticazione.
 * -Integrare un filtro JWT personalizzato per autenticare le richieste.
 * -Abilitare CORS per consentire richieste provenienti da domini diversi.
 * -Disabilitare CSFR poichè le API REST utilizzano token JWT per la protezione.
 * 
 * Funzionamento:
 * 1. Il bean SecurityFilterChain definisce la catena di filtri di sicurezza.
 * 2. CSRF è disabilitato tramite csrf.disable() perché l'autenticazione avviene con JWT.
 * 3. Gli endpoint "/api/users/login" e "/api/users/register" sono accessibili senza autenticazione.
 * 4. Tutte le altre richieste richiedono che l'utente sia autenticato.
 * 5. Il filtro JwtFilter viene aggiunto prima del filtro standard UsernamePasswordAuthenticationFilter, in modo da intercettare e validare i token JWT in ingresso.
 * 6. CORS è abilitato con configurazione di default per permettere richieste cross-origin.
 * 
***/



package com.example.backend.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import com.example.backend.security.JwtFilter;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.List;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/api/users/login",
                    "/api/users/register",
                    "/api/users/login-google",
                    "/api/product/get-all",
                    "/api/product/get-by-id",
                    "/api/product/get-by-id/**"
                ).permitAll()
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .cors(cors -> cors.configurationSource(corsConfigurationSource()));

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:4200", "https://militared-shop.web.app"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowCredentials(true); // fondamentale per cookie HTTP-only
        configuration.setAllowedHeaders(List.of("*"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}