package org.example.authservice.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.example.authservice.config.RsaKeyConfig;
import org.example.authservice.model.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class JwtService {

    private final RsaKeyConfig rsaKeyConfig;

    public JwtService(RsaKeyConfig rsaKeyConfig) {
        this.rsaKeyConfig = rsaKeyConfig;
    }

    public String generateToken(User user) {

        try {

            List<String> roles = user.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

            PrivateKey privateKey = rsaKeyConfig.getPrivateKey();


            return Jwts.builder()
                    .setSubject(user.getUsername())
                    .setClaims(Map.of("roles", roles))
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + rsaKeyConfig.getKeyExpiration()))
                    .signWith(privateKey, SignatureAlgorithm.RS256)
                    .compact();

        } catch (Exception e) {
            return null;
        }

    }

    public String extractUsername(String token) {

        try {

            PublicKey publicKey = rsaKeyConfig.getPublicKey();

            return Jwts.parserBuilder()
                    .setSigningKey(publicKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();

        } catch (Exception e) {
            return null;
        }
    }

    public boolean validateToken(String token) {

        try {

            return Jwts.parserBuilder()
                    .setSigningKey(rsaKeyConfig.getPublicKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getExpiration().after(new Date());

        } catch (Exception e) {
            return false;
        }

    }

    public Claims parseToken(String token) {

        try {

            return Jwts.parserBuilder()
                    .setSigningKey(rsaKeyConfig.getPublicKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

        } catch (Exception e) {
            return null;
        }

    }

    public List<String> extractRoles(String token) {

        Claims claims = parseToken(token);

        Object rolesObj = claims.get("roles");

        if (rolesObj instanceof List<?> list) {
            return list.stream()
                    .map(Object::toString)
                    .toList();
        }

        return List.of();
    }
}