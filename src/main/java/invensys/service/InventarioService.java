package invensys.service;

import invensys.domain.Movimiento;
import invensys.domain.Producto;
import invensys.domain.TipoMovimiento;
import invensys.dto.EntradaRequest;
import invensys.dto.MovimientoResponse;
import invensys.dto.SalidaRequest;
import invensys.repository.ClienteRepository;
import invensys.repository.MovimientoRepository;
import invensys.repository.ProductoRepository;
import invensys.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventarioService {

    private final MovimientoRepository movimientoRepository;
    private final ProductoRepository productoRepository;
    private final ClienteRepository clienteRepository;
    private final ProveedorRepository proveedorRepository;

    @Transactional
    public MovimientoResponse registrarEntrada(EntradaRequest request) {

        Producto producto = productoRepository.findById(request.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        var proveedor = proveedorRepository.findById(request.getProveedorId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        producto.setStock(producto.getStock() + request.getCantidad());
        productoRepository.save(producto);

        Movimiento movimiento = Movimiento.builder()
                .tipo(TipoMovimiento.ENTRADA)
                .cantidad(request.getCantidad())
                .fecha(LocalDateTime.now())
                .observacion(request.getObservacion())
                .producto(producto)
                .proveedor(proveedor)
                .build();

        movimientoRepository.save(movimiento);

        return toResponse(movimiento);
    }

    @Transactional
    public MovimientoResponse registrarSalida(SalidaRequest request) {

        Producto producto = productoRepository.findById(request.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (producto.getStock() < request.getCantidad()) {
            throw new RuntimeException("Stock insuficiente. Stock actual: " + producto.getStock());
        }

        var cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        producto.setStock(producto.getStock() - request.getCantidad());
        productoRepository.save(producto);

        Movimiento movimiento = Movimiento.builder()
                .tipo(TipoMovimiento.SALIDA)
                .cantidad(request.getCantidad())
                .fecha(LocalDateTime.now())
                .observacion(request.getObservacion())
                .producto(producto)
                .cliente(cliente)
                .build();

        movimientoRepository.save(movimiento);

        return toResponse(movimiento);
    }

    public List<MovimientoResponse> listarMovimientos() {
        return movimientoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<MovimientoResponse> listarPorProducto(Long productoId) {
        return movimientoRepository.findByProductoId(productoId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<MovimientoResponse> listarPorCliente(Long clienteId) {
        return movimientoRepository.findByClienteId(clienteId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<MovimientoResponse> listarPorProveedor(Long proveedorId) {
        return movimientoRepository.findByProveedorId(proveedorId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<MovimientoResponse> listarEntradas() {
        return movimientoRepository.findByTipo(TipoMovimiento.ENTRADA)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<MovimientoResponse> listarSalidas() {
        return movimientoRepository.findByTipo(TipoMovimiento.SALIDA)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private MovimientoResponse toResponse(Movimiento movimiento) {
        return new MovimientoResponse(
                movimiento.getId(),
                movimiento.getTipo().name(),
                movimiento.getCantidad(),
                movimiento.getFecha(),
                movimiento.getObservacion(),
                movimiento.getProducto().getNombre(),
                movimiento.getProveedor() != null ? movimiento.getProveedor().getNombre() : null,
                movimiento.getCliente() != null ? movimiento.getCliente().getNombre() : null
        );
    }
}