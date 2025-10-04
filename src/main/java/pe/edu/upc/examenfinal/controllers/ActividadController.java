package pe.edu.upc.examenfinal.controllers;

import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.ActividadDTO;

import pe.edu.upc.examenfinal.servicesinterfaces.ActividadService;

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
    public List<ActividadDTO> findAll() {
        return actividadService.findAll();
    }

    @PostMapping("/inserta")
    public ActividadDTO create(@RequestBody ActividadDTO dto) {
        return actividadService.create(dto);
    }

    @PutMapping("/modifica/{id}")
    public ActividadDTO update(@PathVariable Long id, @RequestBody ActividadDTO dto) {
        return actividadService.update(id, dto);
    }
}