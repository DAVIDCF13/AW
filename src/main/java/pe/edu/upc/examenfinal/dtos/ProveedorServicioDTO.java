package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProveedorServicioDTO {
    private Long id;
    private String nombre;
    private String contacto;
    private List<Long> productoLocalIds;
}
