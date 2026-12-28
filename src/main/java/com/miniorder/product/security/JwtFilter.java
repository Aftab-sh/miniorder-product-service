package com.miniorder.product.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) 
        {
        	try {
        	    Claims claims = jwtService.extractClaims(header.substring(7));
        	    String email = claims.getSubject();
        	    String role = claims.get("role", String.class);

        	    // Spring Security role ke aage "ROLE_" expect karta hai
        	    List<SimpleGrantedAuthority> authorities = role == null
        	            ? List.of()
        	            : List.of(new SimpleGrantedAuthority("ROLE_" + role));

        	    SecurityContextHolder.getContext().setAuthentication(
        	            new UsernamePasswordAuthenticationToken(email, null, authorities));

        	}
            
            
            catch (Exception e) {
                SecurityContextHolder.clearContext();
            }
        }

        filterChain.doFilter(request, response);
    }
}