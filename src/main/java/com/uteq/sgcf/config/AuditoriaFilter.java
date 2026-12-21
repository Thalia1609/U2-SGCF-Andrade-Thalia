package com.uteq.sgcf.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * FILTRO (nivel Servlet): registra el método HTTP y la URL de cada solicitud,
 * incluso las de rutas inexistentes, porque se ejecuta antes del DispatcherServlet.
 */
@Component
public class AuditoriaFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(AuditoriaFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        String url = request.getRequestURI()
            + (request.getQueryString() != null ? "?" + request.getQueryString() : "");
        log.info("[FILTRO] ENTRADA  {} {}", request.getMethod(), url);
        try {
            chain.doFilter(request, response);
        } finally {
            log.info("[FILTRO] SALIDA   {} {} -> HTTP {}", request.getMethod(), url, response.getStatus());
        }
    }
}
