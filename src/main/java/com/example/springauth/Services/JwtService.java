package com.example.springauth.Services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService implements CommandLineRunner {

    private final RestClient.Builder builder;
    @Value("${jwt.expiry}")
    private int expiry;

    @Value("${jwt.secret}")
    private String secret;

    public JwtService(RestClient.Builder builder) {
        this.builder = builder;
    }

    //    this method is used to create jwt token for us based on payload
public String createToken(Map<String, Object> payload, String email) {
    Date now = new Date();
    Date expiryDate = new Date(now.getTime() + expiry * 1000L);

    return Jwts.builder()
            .setClaims(payload)
            .setSubject(email)
            .setIssuedAt(now)
            .setExpiration(expiryDate)
            .signWith(getSigningKey())
            .compact(); //this converts the builder to a string
}

    private Claims extractAllPayload(String token){
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiry * 1000L);
        return Jwts
                .parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

    }

    public <T> T extractPayload(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllPayload(token);
        return claimsResolver.apply(claims);
    }

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    private Date extractExpiration(String token) {
        return extractPayload(token, Claims::getExpiration);
    }

    private Boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date());
    }

    private String extractEmail(String token) {
        return extractPayload(token, Claims::getSubject);
    }

    private Boolean validateToken(String token) {
        String email = extractEmail(token);
        return (email != null && !isTokenExpired(token));
    }

    private String extractPhoneNumber(String token) {
//        return extractPayload(token, claims -> claims.get("phoneNumber", String.class));
        Claims claims = extractAllPayload(token);
        String number= claims.get("phoneNumber", String.class);
        return number;
    }

    private Object extractPayload(String token, String PayloadKey) {
        Claims claim = extractAllPayload(token);
        return (Object) claim.get(PayloadKey);
    }

    @Override
    public void run(String... args) throws Exception {
        Map<String,Object> mp = new HashMap<>();
        mp.put("email", "a@b.com");
        mp.put("phoneNumber", "1234567890");
        String result = createToken(mp, "rsb");
        System.out.println("Generated JWT Token: " + result);
        System.out.println("Extract phoneNumber from result : "+extractPhoneNumber(result));
        System.out.println("Extract email from result : "+extractPayload(result, "email"));
    }
}