package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PromocionDTO {
    private Long id;
    private String nombre;
    private Double descuento;
    private Long paqueteTuristicoId;
    private Long productoLocalId;
}
