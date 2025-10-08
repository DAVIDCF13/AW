package pe.edu.upc.examenfinal.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.ActividadDTO;

import pe.edu.upc.examenfinal.servicesinterfaces.ActividadService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/actividad")
@CrossOrigin
public class ActividadController {

    private final ActividadService actividadService;

    public ActividadController(ActividadService actividadService) {
        this.actividadService = actividadService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('TURISTA', 'LOCAL', 'ADMINISTRADOR')")
    public List<ActividadDTO> findAll() {
        return actividadService.findAll();
    }

    @PostMapping("/inserta")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'TURISTA')")
    public ActividadDTO create(@Valid @RequestBody ActividadDTO dto) {
        return actividadService.create(dto);
    }

    @PutMapping("/modifica/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'TURISTA')")
    public ActividadDTO update(@PathVariable Long id, @Valid @RequestBody ActividadDTO dto) {
        return actividadService.update(id, dto);
    }
}