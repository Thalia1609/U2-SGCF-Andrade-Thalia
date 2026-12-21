package com.uteq.sgcf.config;

import com.uteq.sgcf.dto.ClienteRequest;
import com.uteq.sgcf.service.ClienteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

/** Registra 5 clientes ficticios al iniciar, usando el mismo servicio (y sus reglas). */
@Configuration
public class CargadorDatos {

    @Bean
    @ConditionalOnProperty(name = "app.datos-iniciales", havingValue = "true")
    CommandLineRunner cargarClientes(ClienteService service) {
        return args -> {
            service.registrar(new ClienteRequest("1700000001", "NATURAL", "Carlos Mendoza Vera",
                "carlos.mendoza@example.com", "0991111111", "Av. Quito 123", "Quevedo", new BigDecimal("2000.00"), true));
            service.registrar(new ClienteRequest("1700000002", "NATURAL", "Ana Lucía Paredes",
                "ana.paredes@example.com", "0992222222", "Calle Bolívar 45", "Guayaquil", new BigDecimal("3500.00"), true));
            service.registrar(new ClienteRequest("1790000003001", "EMPRESA", "Comercial Andina S.A.",
                "ventas@comercialandina.example.com", "0993333333", "Av. Amazonas 900", "Quito", new BigDecimal("15000.00"), true));
            service.registrar(new ClienteRequest("1790000004001", "EMPRESA", "Distribuidora El Sol Cía. Ltda.",
                "contacto@elsol.example.com", "0994444444", "Km 5 vía Daule", "Guayaquil", new BigDecimal("25000.00"), true));
            service.registrar(new ClienteRequest("1700000005", "NATURAL", "Luis Alberto Cedeño",
                "luis.cedeno@example.com", "0995555555", "Calle Sucre 78", "Babahoyo", new BigDecimal("1200.00"), false));
        };
    }
}
