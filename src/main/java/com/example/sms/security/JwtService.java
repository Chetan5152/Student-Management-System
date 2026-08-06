package com.example.sms.security;

import java.security.Key;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private static final String SECRET_KEY =
			"mymysecretkeymysecretkeymysecretkey12";
	
	private Key getsignKey() {
		return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	}
	
	public String generateToken(String username) {
		
		return Jwts.builder()
				
				.subject(username)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith((SecretKey)getsignKey())
				.compact();
	}
	public String extractUsername(String token) {
		
		return Jwts.parser()
				.verifyWith((SecretKey) getsignKey())
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.getSubject();
	}
	
	public boolean isTokenValid(String token,String username) {
		
		String extractedUsername = extractUsername(token);
		
		return extractedUsername.equals(username);
	}
}
