package com.example.SpringSecurity2.auth.config;

import com.example.SpringSecurity2.auth.filters.JwtAuthFilter;
import com.example.SpringSecurity2.auth.userDetailService.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {


    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

//    @Bean
//    public AuthTokenFilter authenticationJwtTokenFilter() {
//        return new AuthTokenFilter();
//    }

    @Bean
    public AuthenticationProvider authProvider () {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
      //  provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        provider.setPasswordEncoder(passwordEncoder());
        return (AuthenticationProvider) provider;
    }
         // this method how http request are secured
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .sessionManagement(session-> session
//                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                .csrf(AbstractHttpConfigurer::disable)
//                //.anonymous(anonymous -> anonymous.disable())
//                .authorizeHttpRequests(request-> request
////                        .requestMatchers("/api/auth/refresh").authenticated()
////                        .requestMatchers("/api/**").authenticated()
////                        .requestMatchers("/api/medical/**","/api/motor/**","/api/property/**","/api/travel/**").hasRole("USER")
////                        .requestMatchers("/api/all/**").authenticated()
////                        .requestMatchers("/api/delete**").hasRole("USER")
////                        .requestMatchers("/api/get/**").authenticated()
////                        .requestMatchers("/api/dashboard/**").hasRole("ADMIN")
//                        .anyRequest().permitAll()
//
//
//                )
//
//
//
//
//              .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
//                .exceptionHandling(c-> {
//                    c.authenticationEntryPoint(
//                            new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED));
//                    c.accessDeniedHandler(((request, response,accessDeniedException) ->
//                            response.setStatus(HttpStatus.FORBIDDEN.value())));
//                });
//
//
//               return http.build();

        http
                .csrf(AbstractHttpConfigurer::disable)       // CSRF disable
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()               // sab requests allow
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .formLogin(AbstractHttpConfigurer::disable) // login form disable
                .httpBasic(AbstractHttpConfigurer::disable); // basic auth disable

        return http.build();

    }
}
