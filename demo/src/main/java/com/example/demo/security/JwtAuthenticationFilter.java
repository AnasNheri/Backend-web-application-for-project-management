package com.example.demo.security;

import com.example.demo.CreationTache.services.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.CachingUserDetailsService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component //rend cette classe utilisable automatiquement par Spring
@RequiredArgsConstructor //crée un constructeur avec les champs final (JwtService)
public class JwtAuthenticationFilter extends OncePerRequestFilter { //OncePerRequestFilter : exécute le filtre une seule fois par requête

    private final JwtService jwtService;

    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request, //C’est la requête HTTP reçue du client, Elle contient l’URL, les headers, les paramètres...
            @NonNull HttpServletResponse response, //C’est la réponse HTTP qu’on va renvoyer au client.
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization"); // On regarde dans la requête s’il y a un token, Ce token est souvent dans le header Authorization, et commence par "Bearer ..."
        final String jwt;
        final String userEmail;

        if (authHeader == null || !authHeader.startsWith("Bearer ")) { //si le token n’existe pas ou ne commence pas par "Bearer ", on laisse passer la requête sans rien faire
            filterChain.doFilter(request, response);
            return;
        }

        jwt = authHeader.substring(7); // Supprime "Bearer " (les 7 premiers caractères) pour garder seulement le jwt
        userEmail = jwtService.extractUsername(jwt); // méthode extractUsername à créer dans JwtService, prend le token (jwt) et en extrait le nom d’utilisateur ou l’email qu’il contient
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null){
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);
            if (jwtService.isTokenValid(jwt, userDetails)) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );

                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                SecurityContextHolder.getContext().setAuthentication(authToken);
            }

            filterChain.doFilter(request, response);

        }


        filterChain.doFilter(request, response); // "continue le traitement normal de la requête", après avoir fait les vérifications.
    }
}

