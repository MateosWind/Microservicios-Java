package enviosApp.Repository;

import enviosApp.Entity.EnvioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnvioRepository extends JpaRepository<EnvioEntity, Long> {


    List<EnvioEntity> findByDestinatarioId(Long destinatarioId);
}