package pe.edu.upeu.sisventas1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sisventas1.entity.ProductoEntity;


public interface ProductoRepository extends JpaRepository<ProductoEntity, Long> {
}
