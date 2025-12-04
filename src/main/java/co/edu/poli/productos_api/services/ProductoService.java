package co.edu.poli.productos_api.services;

import java.util.List;
import java.util.Optional;

import co.edu.poli.productos_api.model.Producto;

public interface ProductoService {

    List<Producto> findAll();

    Optional<Producto> findById(Long id);

    Producto save(Producto producto);

    void deleteById(Long id);
}
