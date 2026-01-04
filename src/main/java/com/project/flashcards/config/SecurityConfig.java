package com.project.flashcards.config;

import com.project.flashcards.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	// konfiguracja bezpieczenstwa
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
        	// wylaczenie csrf
            .csrf(csrf -> csrf.disable())
            // ktore strony sa dostepne dla kazdego
            .authorizeHttpRequests(auth -> auth
            		// wszytsko co tutaj wypisane jest publiczne 
                .requestMatchers(
                    "/VAADIN/**",
                    "/frontend/**",
                    "/webjars/**",
                    "/favicon.ico",
                    "/HEARTBEAT/**",
                    "/UIDL/**"
                ).permitAll()
                .requestMatchers("/login").permitAll()
                // wszytsko co inne wymaga zalogowania
                .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults());

        return http.build();
    }


    // uzytkownicy 
    @Bean
    public UserDetailsService userDetailsService(UserRepository repo) {
    	// szukamy uzytkownika w bazie po danych, tworzymy obiekt springS na podstawie informacji z bazy 
        return username -> repo.findByUsername(username)
                .map(user -> org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
                        .password(user.getPassword())
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }



    // brak szufrowania
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}
