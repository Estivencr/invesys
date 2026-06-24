package invensys.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class MovimientoResponse {

    private Long id;
    private String tipo;
    private Integer cantidad;
    private LocalDateTime fecha;
    private String observacion;
    private String producto;
    private String proveedor;
    private String cliente;
}