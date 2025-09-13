package DestinatarioApp.Repository;

import DestinatarioApp.Entity.DestinatarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DestinatarioRepository extends JpaRepository <DestinatarioEntity, Long> {
}
