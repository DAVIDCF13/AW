package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OpinionTuristaDTO {
    private Long id;
    private String comentario;
    private Integer calificacion;
    private Long usuarioId;
    private Long destinoId;
}
