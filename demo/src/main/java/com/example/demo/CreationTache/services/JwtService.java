package com.example.demo.CreationTache.services;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService { //gérer les opérations sur le JWT (extraire les infos, vérifier la validité...)

    private static final String SECRET_KEY = "KmA8U9bHLWqGo+alwRf4hBjcAhtciVuPSaINmKLkegQ="; //Clé secrète utilisée pour signer et vérifier les JWT
    public String extractUsername(String token) { //Méthode prévue pour extraire l’email ou le nom d’utilisateur depuis le token
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) { //Méthode générique qui extrait une information spécifique du token (ex : email, date d’expiration...)
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims); //une fonction qui choisit quoi extraire
    }

    public String generateToken(UserDetails userDetails){
        return generateToken(new HashMap<>(), userDetails);
    }

    public String generateToken(
            Map<String, Object> extraClaims,
            UserDetails userDetails
    ) {
        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 24h
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid (String token, UserDetails userDetails){
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Claims extractAllClaims(String token){ //Elle sert à lire toutes les informations contenues dans un JWT (claims)
        return Jwts
                .parserBuilder() //créer un parser (analyseur) pour lire/décrypter le token
                .setSigningKey(getSignInKey()) //On donne au parser la clé secrète (obtenue avec getSignInKey()) pour qu’il puisse vérifier la signature du token
                .build() //On finalise la construction du parser
                .parseClaimsJws(token) //utiliser le parser pour lire et valider le token JWT (Il vérifie si le token est bien signé avec notre clé puis Il décode le contenu).
                .getBody(); //Il retourne le contenu (claims) du token : par exemple, l’email, la date d’expiration, le rôle de l’utilisateur...
    }

    private Key getSignInKey() { //Convertit la clé secrète (au format Base64) en clé utilisable pour signer ou vérifier les JWT
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes); //clé HMAC qui sera utilisée pour signer ou vérifier un JWT
    }
}
