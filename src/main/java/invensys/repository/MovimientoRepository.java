package invensys.repository;

import invensys.domain.Movimiento;
import invensys.domain.TipoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {

    List<Movimiento> findByProductoId(Long productoId);

    List<Movimiento> findByTipo(TipoMovimiento tipo);

    List<Movimiento> findByClienteId(Long clienteId);

    List<Movimiento> findByProveedorId(Long proveedorId);
}
