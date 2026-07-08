package cl.duocuc.esports_auth_api.controller;

import cl.duocuc.esports_auth_api.dto.ApiResponse;
import cl.duocuc.esports_auth_api.dto.UsuarioResponse;
import cl.duocuc.esports_auth_api.dto.PlanResponse;
import cl.duocuc.esports_auth_api.dto.LoginRequest;
import cl.duocuc.esports_auth_api.service.EsportsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/esports")
@RequiredArgsConstructor
@Tag(
        name = "Auth API",
        description = "Microservicio encargado de autenticación y consumo de información desde Core API."
)
public class EsportsController {

    private final EsportsService esportsService;

    @Operation(
            summary = "Login",
            description = "Valida las credenciales del usuario."
    )
    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(esportsService.loginSencillo(loginRequest));
    }

    @Operation(
            summary = "Obtener socios",
            description = "Obtiene el listado de socios desde Core API mediante Feign."
    )
    @GetMapping("/socios")
    public ResponseEntity<ApiResponse<List<UsuarioResponse>>> obtenerSocios() {
        return ResponseEntity.ok(esportsService.listarSocios());
    }

    @Operation(
            summary = "Obtener planes",
            description = "Obtiene el listado de planes desde Core API mediante Feign."
    )
    @GetMapping("/planes")
    public ResponseEntity<ApiResponse<List<PlanResponse>>> obtenerPlanes() {
        return ResponseEntity.ok(esportsService.listarPlanes());
    }

    @Operation(
            summary = "Saludo",
            description = "Retorna un mensaje de bienvenida."
    )
    @GetMapping("/saludo")
    public ResponseEntity<String> saludoBienvenida() {
        return ResponseEntity.ok("Bienvenido al portal de E-Sports");
    }

    @Operation(
            summary = "Versión",
            description = "Retorna la versión actual de la API."
    )
    @GetMapping("/version")
    public ResponseEntity<String> obtenerVersion() {
        return ResponseEntity.ok("Versión de la API: 1.0.0");
    }
}