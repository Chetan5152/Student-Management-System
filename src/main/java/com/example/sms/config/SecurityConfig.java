package com.example.sms.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.sms.security.CustomUserDetailsService;
import com.example.sms.security.JwtAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		http
		    .csrf(csrf -> csrf.disable())
		    
		    .sessionManagement(session ->
		                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		    
		    .authorizeHttpRequests(auth -> auth
		    		.requestMatchers("/users/register","/users/login","/v3/api-docs/**","/swagger-ui/**","/swagger-ui.html").permitAll()
		    		.anyRequest().authenticated()
		    )
		   .authenticationProvider(authenticationProvider())
		   
		   .addFilterBefore(jwtAuthenticationFilter, 
				   UsernamePasswordAuthenticationFilter.class);
		
		return http.build();
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config)
	        throws Exception {
		return config.getAuthenticationManager();	
    }
	
	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(customUserDetailsService);
		
		authProvider.setPasswordEncoder(passwordEncoder());
		
		return authProvider;
	}
}
