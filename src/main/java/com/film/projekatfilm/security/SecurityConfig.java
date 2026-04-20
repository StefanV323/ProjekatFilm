package com.film.projekatfilm.security;

import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.repository.KorisnikRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
public class SecurityConfig {

    private final KorisnikRepository korisnikRepository;
    private final SessionKorisnikFilter sessionKorisnikFilter;

    public SecurityConfig(KorisnikRepository korisnikRepository, SessionKorisnikFilter sessionKorisnikFilter) {
        this.korisnikRepository = korisnikRepository;
        this.sessionKorisnikFilter = sessionKorisnikFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/posts", "/post/**", "/login", "/register", "/js/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/account", "/account/report", "/addPost", "/addComment", "/deletePost/**", "/deleteComment/**", "/reportPost/**", "/reportComment/**", "/logout").authenticated()
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .successHandler(authenticationSuccessHandler())
                        .failureUrl("/login?error=true")
                        .permitAll()
                ).exceptionHandling(exception -> exception
                        .accessDeniedPage("/403")
                ).logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/posts")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                ).addFilterAfter(sessionKorisnikFilter,
                        org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

        return httpSecurity.build();
    }

    @Bean
    public AuthenticationSuccessHandler authenticationSuccessHandler() {
        return (request, response, authentication) -> {

            String email = authentication.getName();
            Korisnik korisnik = korisnikRepository.findByEmail(email);

            request.getSession().setAttribute("logovanKorisnik", korisnik);

            response.sendRedirect("/posts");
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }


}
