package com.example.skeleton.redis;

import org.redisson.api.RateIntervalUnit;
import org.redisson.api.RRateLimiter;
import org.redisson.api.RedissonClient;
import org.redisson.api.RateType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class RateLimiterFilter extends OncePerRequestFilter {

    private final RedissonClient redisson;

    public RateLimiterFilter(RedissonClient redisson) {
        this.redisson = redisson;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        RRateLimiter limiter = redisson.getRateLimiter("API_LIMITER");
        limiter.trySetRate(RateType.OVERALL, 10, 1, RateIntervalUnit.MINUTES);

        if (!limiter.tryAcquire()) {
            res.setStatus(429);
            res.getWriter().write("Rate limit exceeded");
            return;
        }
        chain.doFilter(req, res);
    }
}
