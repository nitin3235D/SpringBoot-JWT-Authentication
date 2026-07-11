package com.nb;

import java.util.Base64;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

public class launch {

	public static void main(String[] args) {
		
		
	SecretKey key =	Jwts.SIG.HS512.key().build();
	String encodeToString = Base64.getEncoder().encodeToString(key.getEncoded());
	
	System.out.println(encodeToString);
	
	}

}
