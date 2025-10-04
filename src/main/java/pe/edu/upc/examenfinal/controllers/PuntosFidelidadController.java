package pe.edu.upc.examenfinal.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.PuntosFidelidadDTO;
import pe.edu.upc.examenfinal.entities.PuntosFidelidad;
import pe.edu.upc.examenfinal.entities.Usuario;
import pe.edu.upc.examenfinal.servicesinterfaces.PuntosFidelidadService;

import java.util.List;

@RestController
@RequestMapping("/puntosFidelidad")
@CrossOrigin
public class PuntosFidelidadController {

    private final PuntosFidelidadService puntosFidelidadService;

    public PuntosFidelidadController(PuntosFidelidadService puntosFidelidadService) {
        this.puntosFidelidadService = puntosFidelidadService;
    }

    @GetMapping
    public ResponseEntity<List<PuntosFidelidadDTO>> findAllDTO() {
        return new ResponseEntity<>(puntosFidelidadService.findAllDTO(), HttpStatus.OK);
    }

    @PostMapping("/inserta")
    public ResponseEntity<PuntosFidelidadDTO> create(@RequestBody PuntosFidelidadDTO dto) {
        ModelMapper mapper = new ModelMapper();
        PuntosFidelidad entity = mapper.map(dto, PuntosFidelidad.class);
        // Para mapear usuario solo con id:
        Usuario u = new Usuario();
        u.setId(dto.getUsuarioId());
        entity.setUsuario(u);

        PuntosFidelidad saved = puntosFidelidadService.create(entity);
        PuntosFidelidadDTO response = mapper.map(saved, PuntosFidelidadDTO.class);
        response.setUsuarioId(saved.getUsuario().getId());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<PuntosFidelidadDTO> update(@PathVariable Long id, @RequestBody PuntosFidelidadDTO dto) {
        ModelMapper mapper = new ModelMapper();
        PuntosFidelidad entity = mapper.map(dto, PuntosFidelidad.class);
        Usuario u = new Usuario();
        u.setId(dto.getUsuarioId());
        entity.setUsuario(u);

        PuntosFidelidad updated = puntosFidelidadService.update(id, entity);
        if (updated == null) return ResponseEntity.notFound().build();

        PuntosFidelidadDTO response = mapper.map(updated, PuntosFidelidadDTO.class);
        response.setUsuarioId(updated.getUsuario().getId());
        return ResponseEntity.ok(response);
    }
}