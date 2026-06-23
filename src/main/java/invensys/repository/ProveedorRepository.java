package invensys.repository;

import invensys.domain.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {

    Optional<Proveedor> findByDocumento(String documento);

    List<Proveedor> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByDocumento(String documento);

    boolean existsByEmail(String email);
}