package com.example.employees.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** Logs incoming HTTP request headers while masking credentials and session data. */
@Component
public class HttpHeadersLoggingFilter extends OncePerRequestFilter {

    private static final Logger LOGGER = LoggerFactory.getLogger(HttpHeadersLoggingFilter.class);
    private static final String MASKED_VALUE = "[REDACTED]";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        Map<String, String> headers = new LinkedHashMap<>();
        Enumeration<String> headerNames = request.getHeaderNames();

        if (headerNames != null) {
            for (String headerName : Collections.list(headerNames)) {
                String headerValue = request.getHeader(headerName);
                headers.put(headerName, isSensitiveHeader(headerName) ? MASKED_VALUE : headerValue);
            }
        }

        LOGGER.info("HTTP request: method={}, uri={}, headers={}",
                request.getMethod(), request.getRequestURI(), headers);

        filterChain.doFilter(request, response);
    }

    private boolean isSensitiveHeader(String headerName) {
        String normalizedName = headerName.toLowerCase(Locale.ROOT);
        return normalizedName.equals("authorization")
                || normalizedName.equals("proxy-authorization")
                || normalizedName.equals("cookie")
                || normalizedName.equals("set-cookie")
                || normalizedName.equals("x-api-key")
                || normalizedName.equals("api-key")
                || normalizedName.equals("x-auth-token")
                || normalizedName.equals("x-access-token")
                || normalizedName.equals("access-token")
                || normalizedName.equals("refresh-token");
    }
}
