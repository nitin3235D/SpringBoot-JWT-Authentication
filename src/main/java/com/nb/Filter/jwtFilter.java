package com.nb.Filter;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.nb.jwtToken;
import com.nb.service.MyService;


@Component
public class jwtFilter extends OncePerRequestFilter{

	
	@Autowired
	private jwtToken jwtToken;
	
	@Autowired
	private MyService myService;
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		

		String token = request.getHeader("Authorization");
		if(token !=null && token.startsWith("Bearer")) {
			// token procession
			
			// check token expirey- 
			
			token = token.substring(7);
			
			boolean expired = 	jwtToken.tokenIsExpired(token);
			if(!expired) {
			
				String username = jwtToken.getUsernameFromToken(token);
					if(username !=null && SecurityContextHolder.getContext().getAuthentication() == null ) {
				
						UserDetails user = myService.loadUserByUsername(username);
							if(user != null) {
			
								UsernamePasswordAuthenticationToken up =	new UsernamePasswordAuthenticationToken(user, token, user.getAuthorities());
								SecurityContextHolder.getContext().setAuthentication(up);
						
							}
							
					}else {
						System.out.println("Username not found in the token");
						}
			
				}else {
						System.out.println("token is expired");
						}
	
		
			}
			filterChain.doFilter(request, response);
		}

}
