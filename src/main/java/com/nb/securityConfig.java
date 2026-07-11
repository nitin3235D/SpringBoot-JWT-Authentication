package com.nb;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.nb.Filter.jwtFilter;




@Configuration

public class securityConfig {

	@Autowired
	private jwtFilter jwtFilter;
	
	
	@Bean
 public SecurityFilterChain  securityFilterChain(HttpSecurity http) throws Exception {


	    System.out.println("========== My Security Loaded ==========");
		
		http
		.csrf().disable()
		.authorizeHttpRequests()
		.antMatchers("/api/admin").hasRole("ADMIN")
		.antMatchers("/api/member").hasRole("MEMBER")
		.anyRequest().permitAll()
		.and()
		.sessionManagement()
		.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
		
		http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		
		
		return http.build();
		
 }
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception{
		
		return authConfig.getAuthenticationManager();
	}
	
	
	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	
	
}
