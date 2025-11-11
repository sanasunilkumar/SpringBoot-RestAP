package com.sana.sunil.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class ConfigSecurity {

    @Bean
    public InMemoryUserDetailsManager method() {
        UserDetails u1 = User.builder()
                .username("praveen")
                .password("{noop}12")
                .roles("ADMIN")
                .build();

        UserDetails u2 = User.builder()
                .username("sai")
                .password("{noop}1")
                .roles("MANAGER")
                .build();

        return new InMemoryUserDetailsManager(u1, u2);
    }

    @Bean
    public SecurityFilterChain method1(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers(HttpMethod.DELETE, "/user/**").hasRole("ADMIN") // ✅ Corrected
                .anyRequest().authenticated()
            )
            .httpBasic()
            .and()
            .csrf().disable();

        return http.build();
    }
}
