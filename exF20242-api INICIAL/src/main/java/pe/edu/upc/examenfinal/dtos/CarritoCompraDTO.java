package pe.edu.upc.examenfinal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarritoCompraDTO {
    private Long id;
    private Long usuarioId;
    private List<DetalleCarritoDTO> detalles;
}