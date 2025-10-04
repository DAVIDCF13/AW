package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservaDTO {
    private Long id;
    private Long alojamientoId;
    private Long paqueteTuristicoId;
    private Long transporteId;
    private LocalDate fecha;
    private Integer cantidadPersonas;
}