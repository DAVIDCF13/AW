package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.OpinionTuristaDTO;
import pe.edu.upc.examenfinal.entities.OpinionTurista;
import pe.edu.upc.examenfinal.servicesinterfaces.OpinionTuristaService;

import java.util.List;

@RestController
@RequestMapping("/opinionTurista")
@CrossOrigin
public class OpinionTuristaController {

    private final OpinionTuristaService opinionTuristaService;

    public OpinionTuristaController(OpinionTuristaService opinionTuristaService) {
        this.opinionTuristaService = opinionTuristaService;
    }

    @GetMapping
    public ResponseEntity<List<OpinionTuristaDTO>> findAll() {
        List<OpinionTuristaDTO> listaDTO = opinionTuristaService.findAll()
                .stream()
                .map(this::toDTO)
                .toList();

        return new ResponseEntity<>(listaDTO, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<OpinionTuristaDTO> create(@RequestBody OpinionTuristaDTO dto) {
        OpinionTurista opinion = opinionTuristaService.create(dto);
        return new ResponseEntity<>(toDTO(opinion), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OpinionTuristaDTO> update(@PathVariable Long id, @RequestBody OpinionTuristaDTO dto) {
        OpinionTurista updated = opinionTuristaService.update(id, dto);
        if (updated != null) {
            return new ResponseEntity<>(toDTO(updated), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    private OpinionTuristaDTO toDTO(OpinionTurista op) {
        OpinionTuristaDTO dto = new OpinionTuristaDTO();
        dto.setId(op.getId());
        dto.setComentario(op.getComentario());
        dto.setCalificacion(op.getCalificacion());
        dto.setUsuarioId(op.getUsuario() != null ? op.getUsuario().getId() : null);
        dto.setDestinoId(op.getDestino() != null ? op.getDestino().getId() : null);
        return dto;
    }
}
