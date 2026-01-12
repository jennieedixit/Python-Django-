package security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

public class JwtUtil {

    // secret key - keep it secret and long in prod (store in env)
    private static final Key key = Keys.hmacShaKeyFor("supersecretkey_supersecretkey_32bytes".getBytes());
    private static final long EXPIRATION_MS = 1000L * 60 * 60 * 4; // 4 hours

    public static String generateToken(String username, Set<String> roles) {
        String rolesStr = roles.stream().collect(Collectors.joining(","));
        return Jwts.builder()
                .setSubject(username)
                .claim("roles", rolesStr)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(key)
                .compact();
    }

    public static Jws<Claims> parseToken(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    }

    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (JwtException ex) {
            return false;
        }
    }

    public static String getUsername(String token) {
        Jws<Claims> jws = parseToken(token);
        return jws.getBody().getSubject();
    }

    public static Set<String> getRoles(String token) {
        Jws<Claims> jws = parseToken(token);
        String roles = jws.getBody().get("roles", String.class);
        if (roles == null || roles.isEmpty()) return Set.of();
        return Set.of(roles.split(","));
    }
}