package pe.edu.upeu.sisventas1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.sisventas1.entity.PagoEntity;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<PagoEntity, Long> {

    List<PagoEntity> findByVentaId(Long ventaId);
}
