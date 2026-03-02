package Jwt_auth.Auth_Config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class JwtServices {
    private static final String jwtSecretKey = "asdfghjklghsdfgjboiuylkjhvbvcxcjkjhgfdsdfg";   //Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));  // to generate the secret key we can use this method but here we directly initialize it as a string

    private SecretKey generateSecreteKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public static final long JWT_Token_Validity = 5*60*60; // 24 hours in milliseconds

    public String generateToken(UserDetails userDetails){
        Map<String,Object> claims = new HashMap<>();
        claims.put("roles", userDetails.getAuthorities());
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claims(claims)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + JWT_Token_Validity * 1000))
                .signWith(generateSecreteKey())
                .compact();

    }


    // method to extract claims from token
    public <T> T extractClaims(String token, Function<Claims,T> resolver){
        return resolver.apply(getAllClaimsFromToken(token));
    }

    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parser()                    //parserBuilder() is deprecated in the latest version of jjwt, so we can directly use parser() method to parse the token
                .verifyWith(generateSecreteKey())
                .build()
                .parseSignedClaims(token)      //parseClaimsJws(token) is deprecated in the latest version of jjwt, so we can directly use parseSignedClaims(token) method to parse the token
                .getPayload();                 // getBody() is deprecated in the latest version of jjwt, so we can directly use getPayload() method to get the claims from the token
    }



    // method to extract username from token
    public String getUsernameFromToken(String token){
        return extractClaims(token, Claims::getSubject);
    }

    // method to check if the token is expired
    public Boolean isTokenExpired(String token){
        return getExpirationDate(token).before(new Date());
    }

    // method to get expiration date from token
    private Date getExpirationDate(String token) {
        return extractClaims(token, Claims::getExpiration);
    }

    // method to validate the token
    public Boolean validateToken(String token, UserDetails userDetails){
        return getUsernameFromToken(token).equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}
