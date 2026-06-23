package invensys.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProveedorResponse {

    private Long id;
    private String nombre;
    private String documento;
    private String email;
    private String telefono;
    private String direccion;
}