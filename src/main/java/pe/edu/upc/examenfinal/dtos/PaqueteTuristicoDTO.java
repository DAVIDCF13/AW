package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaqueteTuristicoDTO {
    private Long id;
    private String nombre;
    private Double precio;
    private Long reservaId;
    private Long promocionId;
    private Long paqueteActividadId;
}