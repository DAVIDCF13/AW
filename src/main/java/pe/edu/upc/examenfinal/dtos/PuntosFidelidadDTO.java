package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PuntosFidelidadDTO {
    private Long id;
    private Long usuarioId;
    private Integer puntosAcumulados;
}
