package com.sap.concur.hca.milenalab.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;

@Configuration
@EnableWebSecurity
@Order(1)
@Slf4j
public class SecurityConfig {

    @Bean
    @Profile("cloud")
    public SecurityFilterChain securityFilterChainCloud(HttpSecurity http) throws Exception {

        log.info("Creating security filter for Cloud profile");

        http
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .securityMatchers(securityMatcher -> securityMatcher.requestMatchers(antMatcher("/actuator/health")))
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                //   .csrf(AbstractHttpConfigurer::disable)
                .logout(AbstractHttpConfigurer::disable)
                .anonymous(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .headers(header -> header.frameOptions(HeadersConfigurer.FrameOptionsConfig::deny))
                .headers(header -> header.contentSecurityPolicy(config -> config.policyDirectives("none")));

        return http.build();
    }

    @Bean
    @Profile("!cloud")
    public SecurityFilterChain securityFilterChainLocal(HttpSecurity http) throws Exception {

        log.info("Creating security filter for non Cloud profile");

        http
                .cors(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .csrf(AbstractHttpConfigurer::disable)
                .logout(AbstractHttpConfigurer::disable)
                .anonymous(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .headers(header -> header.frameOptions(HeadersConfigurer.FrameOptionsConfig::deny))
                .headers(header -> header.contentSecurityPolicy(config -> config.policyDirectives("none")));

        return http.build();
    }
}