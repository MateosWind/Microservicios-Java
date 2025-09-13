package enviosApp.Controller;

import enviosApp.Entity.EnvioEntity;
import enviosApp.Entity.EstadoEnvio;
import enviosApp.Repository.EnvioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/envios")
public class EnvioController {

    private final EnvioRepository repo;

    public EnvioController(EnvioRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<EnvioEntity> crear(@RequestBody EnvioEntity envio) {
        envio.setFechaCreacion(Instant.now());
        envio.setEstado(EstadoEnvio.CREADO);
        return ResponseEntity.ok(repo.save(envio));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnvioEntity> porId(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<EnvioEntity>> porDestinatario(@RequestParam Long destinatarioId) {
        return ResponseEntity.ok(repo.findByDestinatarioId(destinatarioId));
    }
}