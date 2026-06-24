package invensys.controller;

import invensys.dto.EntradaRequest;
import invensys.dto.MovimientoResponse;
import invensys.dto.SalidaRequest;
import invensys.service.InventarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventario")
@RequiredArgsConstructor
public class InventarioController {

    private final InventarioService inventarioService;

    @PostMapping("/entrada")
    public ResponseEntity<MovimientoResponse> registrarEntrada(@Valid @RequestBody EntradaRequest request) {
        return ResponseEntity.ok(inventarioService.registrarEntrada(request));
    }

    @PostMapping("/salida")
    public ResponseEntity<MovimientoResponse> registrarSalida(@Valid @RequestBody SalidaRequest request) {
        return ResponseEntity.ok(inventarioService.registrarSalida(request));
    }

    @GetMapping("/movimientos")
    public ResponseEntity<List<MovimientoResponse>> listarMovimientos(
            @RequestParam(required = false) Long productoId,
            @RequestParam(required = false) Long clienteId,
            @RequestParam(required = false) Long proveedorId,
            @RequestParam(required = false) String tipo) {

        if (productoId != null) {
            return ResponseEntity.ok(inventarioService.listarPorProducto(productoId));
        }

        if (clienteId != null) {
            return ResponseEntity.ok(inventarioService.listarPorCliente(clienteId));
        }

        if (proveedorId != null) {
            return ResponseEntity.ok(inventarioService.listarPorProveedor(proveedorId));
        }

        if ("ENTRADA".equalsIgnoreCase(tipo)) {
            return ResponseEntity.ok(inventarioService.listarEntradas());
        }

        if ("SALIDA".equalsIgnoreCase(tipo)) {
            return ResponseEntity.ok(inventarioService.listarSalidas());
        }

        return ResponseEntity.ok(inventarioService.listarMovimientos());
    }
}

