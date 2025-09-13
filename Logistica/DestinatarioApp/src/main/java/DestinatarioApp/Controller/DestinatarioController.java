package DestinatarioApp.Controller;

import DestinatarioApp.Entity.DestinatarioEntity;
import DestinatarioApp.Interface.EnviosClient;
import DestinatarioApp.Repository.DestinatarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/destinatarios")
public class DestinatarioController {

    private final DestinatarioRepository repo;
    private final EnviosClient enviosClient;

    public DestinatarioController(DestinatarioRepository repo, EnviosClient enviosClient) {
        this.repo = repo;
        this.enviosClient = enviosClient;
    }

    @PostMapping
    public ResponseEntity<DestinatarioEntity> crear(@RequestBody DestinatarioEntity d) {
        return ResponseEntity.ok(repo.save(d));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DestinatarioEntity> porId(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/envios")
    public ResponseEntity<?> envios(@PathVariable Long id) {
        return repo.findById(id)
                .map(d -> ResponseEntity.ok(enviosClient.findByDestinatario(id)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<DestinatarioEntity>> listar() {
        return ResponseEntity.ok(repo.findAll());
    }
}
