package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.PaqueteActividadDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.PaqueteActividadService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/paqueteActividad")
@CrossOrigin
public class PaqueteActividadController {

    private final PaqueteActividadService service;

    public PaqueteActividadController(PaqueteActividadService service) {
        this.service = service;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('LOCAL', 'ADMINISTRADOR')")
    public ResponseEntity<List<PaqueteActividadDTO>> findAll() {
        return new ResponseEntity<>(service.findAllDTO(), HttpStatus.OK);
    }

    @PostMapping("/inserta")
    @PreAuthorize("hasAnyRole('LOCAL', 'ADMINISTRADOR')")
    public ResponseEntity<PaqueteActividadDTO> create(@Valid @RequestBody PaqueteActividadDTO dto) {
        PaqueteActividadDTO saved = service.create(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    @PreAuthorize("hasAnyRole('LOCAL', 'ADMINISTRADOR')")
    public ResponseEntity<PaqueteActividadDTO> update(@PathVariable Long id, @Valid @RequestBody PaqueteActividadDTO dto) {
        PaqueteActividadDTO updated = service.update(id, dto);

        if (updated == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
}