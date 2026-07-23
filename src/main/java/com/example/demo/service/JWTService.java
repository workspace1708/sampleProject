package com.example.demo.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {
	private Logger log = LoggerFactory.getLogger(JWTService.class);
	private final String secret = "ValidationSuccessfulAndTheKeyIs1234254653635";

	private final SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());

	@SuppressWarnings("deprecation")
	public String generateToken(String userName) {
		return Jwts.builder().setSubject(userName).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+600000)).signWith(key).compact();
	}

	public String getUsername(String token) {
		return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
	}

	public boolean validate(String token) {
		try {
			Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
			return true;
		} catch (Exception e) {
			if (e.getMessage().contains("JWT expired")) {
				System.out.println("JWT Token Expired");
				log.error("JWT Token Expired");
			}
			return false;
		}
	}
}
