package com.ecommerce.Security;

import com.ecommerce.Util.JWTFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class FilterChain {

    private final JWTFilter jwtFilter;

    public FilterChain(JWTFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{

   return http.authorizeHttpRequests(

            configure->configure
                    .requestMatchers("/user/login","/user/register").permitAll()
                    .requestMatchers( "/v3/**","/swagger-ui/**").permitAll()
                    .requestMatchers("/product").hasRole("USER")
                    .requestMatchers("/cart/**").hasRole("USER")
                    .requestMatchers( "/swagger-ui/**").permitAll()

           )
            .csrf(AbstractHttpConfigurer::disable)
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .build();
    }

}
