package com.uteq.sgcf.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * INTERCEPTOR (nivel Spring MVC): mide el tiempo de procesamiento de cada solicitud,
 * desde preHandle hasta afterCompletion. Solo actúa en las rutas registradas en WebConfig.
 */
@Component
public class TiempoInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(TiempoInterceptor.class);
    private static final String INICIO = "tiempoInicio";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute(INICIO, System.nanoTime());
        return true;   // continúa con el controlador
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        Object inicio = request.getAttribute(INICIO);
        if (inicio instanceof Long t0) {
            double ms = (System.nanoTime() - t0) / 1_000_000.0;
            log.info("[INTERCEPTOR] {} {} procesada en {} ms (HTTP {})",
                request.getMethod(), request.getRequestURI(), String.format("%.2f", ms), response.getStatus());
        }
    }
}
