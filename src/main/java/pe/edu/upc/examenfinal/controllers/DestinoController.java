package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.entities.Destino;
import pe.edu.upc.examenfinal.servicesinterfaces.DestinoService;

import java.util.List;

@RestController
@RequestMapping("/destino")
@CrossOrigin
public class DestinoController {
    private final DestinoService destinoService;

    public DestinoController(DestinoService destinoService) {
        this.destinoService = destinoService;
    }

    @GetMapping
    public ResponseEntity<List<Destino>> findAll() {
        return new ResponseEntity<>(destinoService.findAll(), HttpStatus.OK);
    }

    @PostMapping("/inserta")
    public ResponseEntity<Destino> create(@RequestBody Destino destino) {
        return new ResponseEntity<>(destinoService.create(destino), HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<Destino> update(@PathVariable Long id, @RequestBody Destino destino) {
        return new ResponseEntity<>(destinoService.update(id, destino), HttpStatus.OK);
    }
}
