package cl.duoc.gateway_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class GatewayInfoController {

    @GetMapping("/gateway/esports-info")
    public Map<String, Object> obtenerInformacionGateway() {
        return Map.of(
                "sistema", "Esports Platform",
                "gateway", "api-gateway",
                "estado", "OK",
                "version", "1.0",
                "responsable", "Fabricio Arroyo",
                "rutasDisponibles", List.of(
                        "/api/v1/esports/**",
                        "/api/**"
                )
        );
    }
}