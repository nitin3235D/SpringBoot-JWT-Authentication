package com.nb.payload;

// it is a dto class just to call it payload


import lombok.Data;

@Data
public class JwtAuthRequest {
	
	
	private String username;
	private String password;
	
}
