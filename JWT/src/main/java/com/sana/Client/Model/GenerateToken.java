package com.sana.Client.Model;

import java.awt.RenderingHints.Key;
import java.sql.Date;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.WeakKeyException;

public class GenerateToken {

	String security ="sanasunilkumar20@gmail.comsanasunilkumar2@gmail.com";
	
	public String Token(loginmodel lm)
	{
		return Jwts.builder().subject(lm.getUsername()).issuer("Sunil Kumar").issuedAt(new Date(System.currentTimeMillis())).expiration(new Date(System.currentTimeMillis()+600000)).signWith(Keys.hmacShaKeyFor(security.getBytes())).compact();
	}
	
	
	public boolean isValid(String Token)
	{
		try {
			Jwts.parser().verifyWith(Keys.hmacShaKeyFor(security.getBytes())).build().parseSignedClaims(Token);
			return true;
		} catch (WeakKeyException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		
	}
}
