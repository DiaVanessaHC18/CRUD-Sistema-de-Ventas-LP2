package pe.edu.upeu.sisventas1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sisventas1.entity.VentaEntity;

import java.util.Optional;

public interface VentaRepository extends JpaRepository<VentaEntity, Long> {
    Optional<VentaEntity> findTopByOrderByIdDesc();
}
