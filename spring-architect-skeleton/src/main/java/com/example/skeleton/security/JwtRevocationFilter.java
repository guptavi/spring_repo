package com.example.skeleton.security;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtRevocationFilter extends OncePerRequestFilter {

    private final StringRedisTemplate redis;

    public JwtRevocationFilter(StringRedisTemplate redis) {
        this.redis = redis;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        // placeholder: extract jti from token (actual JWT parsing omitted)
        String jti = req.getHeader("X-JTI");
        if (jti != null && Boolean.TRUE.equals(redis.hasKey(jti))) {
            res.setStatus(401);
            res.getWriter().write("Token revoked");
            return;
        }
        chain.doFilter(req, res);
    }
}
