package com.pulsedesk.authservice.common.security.jwt;

import com.pulsedesk.authservice.common.helper.AuthUserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

@Service
public class JwtService {

    private final JwtProperties jwtProperties;
    private final SecretKey secretKey;

    public JwtService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        this.secretKey = buildSecretKey();
    }


    private SecretKey buildSecretKey() {
        return Keys.hmacShaKeyFor(
                jwtProperties.secret().getBytes(StandardCharsets.UTF_8)
        );
    }

    private Map<String, Object> buildClaims(AuthUserDetails user) {
        return Map.of(
                JwtConstants.EMAIL, user.getUsername(),
                JwtConstants.ROLE, user.getRole().name()
        );
    }

    public String generateAccessToken(AuthUserDetails user) {
        return generateToken(
                user,
                jwtProperties.accessTokenExpiration(),
                buildClaims(user)
        );
    }

    public String generateRefreshToken(AuthUserDetails user) {
        return generateToken(
                user,
                jwtProperties.refreshTokenExpiration(),
                Map.of()
        );
    }

    private String generateToken(
            AuthUserDetails user,
            Duration expiration,
            Map<String, Object> claims
    ) {

        final Instant issuedAt = Instant.now();
        final Instant expiredAt = issuedAt.plus(expiration);

        return Jwts.builder()
                .claims(claims)
                .subject(user.getId().toString())
                .issuer(jwtProperties.issuer())
                .issuedAt(Date.from(issuedAt))
                .expiration(Date.from(expiredAt))
                .signWith(secretKey)
                .compact();

    }

    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    private <T> T extractClaim(
            String token,
            Function<Claims, T> claimsResolver
    ) {

        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);

    }

    public UUID extractUserId(String token) {
        return UUID.fromString(extractClaim(token, Claims::getSubject));
    }

    public String extractEmail(String token) {
        return extractClaim(
                token,
                claims -> claims.get(JwtConstants.EMAIL, String.class)
        );
    }

    public String extractRole(String token) {
        return extractClaim(
                token,
                claims -> claims.get(JwtConstants.ROLE, String.class)
        );
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(Date.from(Instant.now()));
    }

    public boolean validateToken(String token, AuthUserDetails user) {

        UUID tokenUserId = extractUserId(token);
        return tokenUserId.equals(user.getId()) && !isTokenExpired(token);

    }

}

