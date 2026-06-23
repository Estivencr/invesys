package invensys.service;

import invensys.domain.Proveedor;
import invensys.dto.ProveedorRequest;
import invensys.dto.ProveedorResponse;
import invensys.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorResponse crear(ProveedorRequest request) {

        if (proveedorRepository.existsByDocumento(request.getDocumento())) {
            throw new RuntimeException("Ya existe un proveedor con ese documento");
        }

        if (proveedorRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Ya existe un proveedor con ese email");
        }

        Proveedor proveedor = Proveedor.builder()
                .nombre(request.getNombre())
                .documento(request.getDocumento())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .direccion(request.getDireccion())
                .build();

        proveedorRepository.save(proveedor);

        return toResponse(proveedor);
    }

    public List<ProveedorResponse> listar() {
        return proveedorRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ProveedorResponse obtenerPorId(Long id) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        return toResponse(proveedor);
    }

    public List<ProveedorResponse> buscarPorNombre(String nombre) {
        return proveedorRepository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ProveedorResponse actualizar(Long id, ProveedorRequest request) {

        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        proveedor.setNombre(request.getNombre());
        proveedor.setDocumento(request.getDocumento());
        proveedor.setEmail(request.getEmail());
        proveedor.setTelefono(request.getTelefono());
        proveedor.setDireccion(request.getDireccion());

        proveedorRepository.save(proveedor);

        return toResponse(proveedor);
    }

    public void eliminar(Long id) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        proveedorRepository.delete(proveedor);
    }

    private ProveedorResponse toResponse(Proveedor proveedor) {
        return new ProveedorResponse(
                proveedor.getId(),
                proveedor.getNombre(),
                proveedor.getDocumento(),
                proveedor.getEmail(),
                proveedor.getTelefono(),
                proveedor.getDireccion()
        );
    }
}