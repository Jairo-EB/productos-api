package co.edu.poli.productos_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.poli.productos_api.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
