package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.PaqueteTuristicoDTO;
import pe.edu.upc.examenfinal.entities.PaqueteActividad;
import pe.edu.upc.examenfinal.entities.PaqueteTuristico;
import pe.edu.upc.examenfinal.entities.Promocion;
import pe.edu.upc.examenfinal.entities.Reserva;
import pe.edu.upc.examenfinal.servicesinterfaces.PaqueteTuristicoService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/paqueteTuristico")
@CrossOrigin
public class PaqueteTuristicoController {

    private final PaqueteTuristicoService service;

    public PaqueteTuristicoController(PaqueteTuristicoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PaqueteTuristicoDTO>> findAll() {
        List<PaqueteTuristicoDTO> dtos = service.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PaqueteTuristicoDTO> create(@RequestBody PaqueteTuristicoDTO dto) {
        PaqueteTuristico saved = service.create(dto);
        return new ResponseEntity<>(convertToDTO(saved), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaqueteTuristicoDTO> update(@PathVariable Long id,
                                                      @RequestBody PaqueteTuristicoDTO dto) {
        PaqueteTuristico updated = service.update(id, dto);
        if (updated != null) {
            return new ResponseEntity<>(convertToDTO(updated), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    private PaqueteTuristicoDTO convertToDTO(PaqueteTuristico p) {
        PaqueteTuristicoDTO dto = new PaqueteTuristicoDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setPrecio(p.getPrecio());
        dto.setReservaId(p.getReservas() != null && !p.getReservas().isEmpty()
                ? p.getReservas().get(0).getId() : null);
        dto.setPromocionId(p.getPromociones() != null && !p.getPromociones().isEmpty()
                ? p.getPromociones().get(0).getId() : null);
        dto.setPaqueteActividadId(p.getPaquetesActividad() != null && !p.getPaquetesActividad().isEmpty()
                ? p.getPaquetesActividad().get(0).getId() : null);
        return dto;
    }
}