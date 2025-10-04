package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.PaqueteActividadDTO;
import pe.edu.upc.examenfinal.entities.PaqueteActividad;
import pe.edu.upc.examenfinal.servicesinterfaces.PaqueteActividadService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/paqueteActividad")
@CrossOrigin
public class PaqueteActividadController {

    private final PaqueteActividadService service;

    public PaqueteActividadController(PaqueteActividadService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PaqueteActividadDTO>> findAll() {
        List<PaqueteActividadDTO> dtos = service.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PaqueteActividadDTO> create(@RequestBody PaqueteActividadDTO dto) {
        PaqueteActividad saved = service.create(dto);
        return new ResponseEntity<>(convertToDTO(saved), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaqueteActividadDTO> update(@PathVariable Long id,
                                                      @RequestBody PaqueteActividadDTO dto) {
        PaqueteActividad updated = service.update(id, dto);
        if (updated != null) {
            return new ResponseEntity<>(convertToDTO(updated), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    private PaqueteActividadDTO convertToDTO(PaqueteActividad p) {
        PaqueteActividadDTO dto = new PaqueteActividadDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setPrecio(p.getPrecio());
        dto.setPaqueteTuristicoId(p.getPaqueteTuristico() != null ? p.getPaqueteTuristico().getId() : null);
        dto.setActividadId(p.getActividades() != null && !p.getActividades().isEmpty()
                ? p.getActividades().get(0).getId()
                : null);
        return dto;
    }
}