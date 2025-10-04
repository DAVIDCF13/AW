package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActividadDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Long paqueteActividadId;
}