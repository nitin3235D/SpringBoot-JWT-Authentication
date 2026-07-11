package com.nb;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtParserBuilder;
import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class jwtToken {
	

		
	
	@Value("${jwt.token.validity}")
	private long JWT_VALIDITY;
	
	@Value("${jwt.secret}")
	private String SECRET_KEY;

	public String generateMyToken(UserDetails userDetails) {
	

		System.out.println("JWT_VALIDITY = " + JWT_VALIDITY);
		System.out.println("USERNAME = " + userDetails.getUsername());
		
		List<String> roles = new ArrayList<String>(); // LIST OF ROLE
		
		for(GrantedAuthority grantedAuthority  :userDetails.getAuthorities())
		{
		roles.add(grantedAuthority.getAuthority());
		}
		
		
	Map<String, Object> claims = 	new HashMap<>();
	claims.put("roles", roles);
		
	String token = Jwts.builder()
	.claims(claims)  //roles
	.subject(userDetails.getUsername())  //username
	.issuedAt(new Date(System.currentTimeMillis()))
	.expiration(new Date(System.currentTimeMillis()+ JWT_VALIDITY*1000))
	.signWith(getKey(), Jwts.SIG.HS512)
	.compact();
	
	return token;
	}
	
	
	
	private SecretKey getKey() {

	    System.out.println("SECRET_KEY = " + SECRET_KEY);

	    byte[] bytes = SECRET_KEY.getBytes();

	    System.out.println("Length = " + bytes.length);

	    SecretKey key = Keys.hmacShaKeyFor(bytes);

	    System.out.println("Generated Key = " + key);

	    return key;
	}
	
	
	
	
	// ======================== Collection info from token ================================//
	
 private Jws<Claims> getAllClaimsFromToken(String token) {
	 
	 
	JwtParserBuilder parser = Jwts.parser();
	Jws<Claims> claims = parser.verifyWith(getKey())
						.build()
						.parseSignedClaims(token);
	 

	return claims;
 }

 public String getUsernameFromToken(String token) {
     return getAllClaimsFromToken(token).getPayload().getSubject();
 }
 
 public boolean tokenIsExpired(String token) {
	Date expiration = getAllClaimsFromToken(token)
					 .getPayload()
					 .getExpiration();
	
	return expiration.before(new Date());
	
	
 }
	
	}
