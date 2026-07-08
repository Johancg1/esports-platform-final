package cl.duocuc.esportscoreapi.controller;

import cl.duocuc.esportscoreapi.entity.Plan;
import cl.duocuc.esportscoreapi.entity.Usuario;
import cl.duocuc.esportscoreapi.service.CoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(
        name = "Core API",
        description = "Microservicio encargado de gestionar socios y planes."
)
public class CoreController {

    @Autowired
    private CoreService coreService;

    @Operation(
            summary = "Obtener socios",
            description = "Retorna el listado completo de socios registrados."
    )
    @GetMapping("/socios")
    public ResponseEntity<List<Usuario>> obtenerSocios() {
        return ResponseEntity.ok(coreService.obtenerSocios());
    }

    @Operation(
            summary = "Obtener planes",
            description = "Retorna el listado completo de planes disponibles."
    )
    @GetMapping("/planes")
    public ResponseEntity<List<Plan>> obtenerPlanes() {
        return ResponseEntity.ok(coreService.obtenerPlanes());
    }

    @Operation(
            summary = "Estado del servicio",
            description = "Verifica que el microservicio Core API se encuentre operativo."
    )
    @GetMapping("/estado")
    public ResponseEntity<String> estado() {
        return ResponseEntity.ok("Core API funcionando correctamente");
    }

    @Operation(
            summary = "Contar socios",
            description = "Retorna la cantidad total de socios registrados."
    )
    @GetMapping("/socios/count")
    public ResponseEntity<Long> contarSocios() {
        return ResponseEntity.ok(coreService.contarSocios());
    }

    @Operation(
            summary = "Contar planes",
            description = "Retorna la cantidad total de planes registrados."
    )
    @GetMapping("/planes/count")
    public ResponseEntity<Long> contarPlanes() {
        return ResponseEntity.ok(coreService.contarPlanes());
    }
}