package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.OpinionLocalDTO;
import pe.edu.upc.examenfinal.entities.OpinionLocal;
import pe.edu.upc.examenfinal.servicesinterfaces.OpinionLocalService;

import java.util.List;

@RestController
@RequestMapping("/opinionLocal")
@CrossOrigin
public class OpinionLocalController {
    private final OpinionLocalService opinionLocalService;

    public OpinionLocalController(OpinionLocalService opinionLocalService) {
        this.opinionLocalService = opinionLocalService;
    }

    @GetMapping
    public ResponseEntity<List<OpinionLocalDTO>> findAll() {
        return new ResponseEntity<>(opinionLocalService.findAll(), HttpStatus.OK);
    }

    @PostMapping("/inserta")
    public ResponseEntity<OpinionLocalDTO> create(@RequestBody OpinionLocalDTO dto) {
        OpinionLocal op = opinionLocalService.create(dto);
        OpinionLocalDTO result = new OpinionLocalDTO(
                op.getId(),
                op.getComentario(),
                op.getCalificacion(),
                op.getUsuario().getId(),
                op.getProductoLocal().getId()
        );
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<OpinionLocalDTO> update(@PathVariable Long id, @RequestBody OpinionLocalDTO dto) {
        OpinionLocal op = opinionLocalService.update(id, dto);
        if(op == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        OpinionLocalDTO result = new OpinionLocalDTO(
                op.getId(),
                op.getComentario(),
                op.getCalificacion(),
                op.getUsuario().getId(),
                op.getProductoLocal().getId()
        );
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}