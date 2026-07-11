package com.nb.controller;

import com.nb.dao.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nb.jwtToken;
import com.nb.entity.User;
import com.nb.payload.JwtAuthRequest;
import com.nb.payload.jwtAuthResponse;

@RestController
@RequestMapping("/api")
public class MyController {
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	private  UserRepo userRepo;

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private jwtToken jwtToken;



	
	
	@PostMapping("/register")
	public String register(@RequestBody User user){

	    user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));


	    
	    userRepo.save(user);

	    return "User Registered";
	}

	@PostMapping("/login")
	public ResponseEntity<jwtAuthResponse> login(@RequestBody JwtAuthRequest jwtAuthRequest) {
		
		System.out.println("*************");
		
	String username =	jwtAuthRequest.getUsername();
	String password = jwtAuthRequest.getPassword();
			
		UserDetails userDetails = authenticate(username, password);
			
		
	
		
		String myToken = jwtToken.generateMyToken(userDetails);
		
	jwtAuthResponse jwtAuthResponse = 	new jwtAuthResponse();
		jwtAuthResponse.setToken(myToken);
		
		
		return new ResponseEntity<>(jwtAuthResponse, HttpStatus.OK);
		
	}
	
	private UserDetails authenticate(String username , String password) {
		
		UsernamePasswordAuthenticationToken userpass = new UsernamePasswordAuthenticationToken(username, password);
		
		Authentication authenticate = 	authenticationManager.authenticate(userpass);
		UserDetails userDetails =  (UserDetails)	authenticate.getPrincipal();
		return userDetails;
	}
	
	@GetMapping("/member")
	public ResponseEntity<String> member() {
		
	return	ResponseEntity.ok("MEMBER ACCESSED");
		
	}
	
	@GetMapping("/admin")
	public ResponseEntity<String> admin() {
		
		return	ResponseEntity.ok("ADMIN ACCESSED");
		
	}
	
}
