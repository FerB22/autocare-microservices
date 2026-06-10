package com.autocare.analytics_service.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class BillingClient {

    private final WebClient.Builder webClientBuilder;

    public BigDecimal obtenerIngresosDelMes(Integer mes, Integer anio) {
        log.info("Consultando ingresos al billing-service para {}/{}", mes, anio);
        try {
            // Aquí usamos la herramienta para viajar a través de Eureka hacia el billing-service
            return webClientBuilder.build()
                    .get()
                    .uri("http://billing-service/api/facturacion/ingresos?mes={mes}&anio={anio}", mes, anio)
                    .retrieve()
                    .bodyToMono(BigDecimal.class)
                    .block(); // Mantenemos el flujo síncrono para ensamblar el reporte
                    
        } catch (Exception e) {
            log.error("Fallo al comunicarse con billing-service: {}", e.getMessage());
            // Si el planeta de facturación está caído, no rompemos el reporte, asumimos 0
            return BigDecimal.ZERO; 
        }
    }
}