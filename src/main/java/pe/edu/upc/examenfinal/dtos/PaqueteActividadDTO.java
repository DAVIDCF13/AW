package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaqueteActividadDTO {
    private Long id;
    private String nombre;
    private Double precio;
    private Long actividadId;
    private Long paqueteTuristicoId;
}