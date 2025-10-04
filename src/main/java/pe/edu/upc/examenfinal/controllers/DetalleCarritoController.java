package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.DetalleCarritoDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.DetalleCarritoService;

import java.util.List;

@RestController
@RequestMapping("/detalleCarrito")
@CrossOrigin
public class DetalleCarritoController {

    private final DetalleCarritoService detalleCarritoService;

    public DetalleCarritoController(DetalleCarritoService detalleCarritoService) {
        this.detalleCarritoService = detalleCarritoService;
    }

    @GetMapping
    public ResponseEntity<List<DetalleCarritoDTO>> findAll() {
        return new ResponseEntity<>(detalleCarritoService.findAllDTO(), HttpStatus.OK);
    }

    @PostMapping("/inserta")
    public ResponseEntity<DetalleCarritoDTO> create(@RequestBody DetalleCarritoDTO dto) {
        return new ResponseEntity<>(detalleCarritoService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<DetalleCarritoDTO> update(@PathVariable Long id, @RequestBody DetalleCarritoDTO dto) {
        DetalleCarritoDTO updated = detalleCarritoService.update(id, dto);
        if(updated == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
}