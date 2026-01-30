package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    //This method converts from Form-based authentication to basic authentication
    //which is dailog box oriented and by using the method 'anyRequest' we are
    // allowing any API request authenticated without applying any security check
    //This means any API will run whatever it is.
    //But in real life, every API should have some security role like
    //some APIs must be protected by userID and password by Admin level and
    //some other by user level.

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf((c) -> c.disable())
                .authorizeHttpRequests((auth) ->
                        auth.anyRequest().authenticated()).httpBasic(Customizer.withDefaults());
        return http.build();
    }                
}
