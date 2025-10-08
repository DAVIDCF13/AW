package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.HistorialPuntosDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.HistorialPuntosService;

import java.util.List;

@RestController
@RequestMapping("/historialPuntos")
@CrossOrigin
public class HistorialPuntosController {

    private final HistorialPuntosService historialPuntosService;

    public HistorialPuntosController(HistorialPuntosService historialPuntosService) {
        this.historialPuntosService = historialPuntosService;
    }

    @GetMapping
    public ResponseEntity<List<HistorialPuntosDTO>> findAll() {
        return new ResponseEntity<>(historialPuntosService.findAllDTO(), HttpStatus.OK);
    }

    @PostMapping("/inserta")
    public ResponseEntity<HistorialPuntosDTO> create(@RequestBody HistorialPuntosDTO dto) {
        return new ResponseEntity<>(historialPuntosService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<HistorialPuntosDTO> update(@PathVariable Long id, @RequestBody HistorialPuntosDTO dto) {
        HistorialPuntosDTO updated = historialPuntosService.update(id, dto);
        if(updated == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
}