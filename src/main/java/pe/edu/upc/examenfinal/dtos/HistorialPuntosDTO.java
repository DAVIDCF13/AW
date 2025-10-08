package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HistorialPuntosDTO {
    private Long id;
    private Long usuarioId;
    private Integer puntos;
    private LocalDate fecha;
}
