package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.PagoDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.PagoService;

import java.util.List;

@RestController
@RequestMapping("/pago")
@CrossOrigin
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @GetMapping
    public ResponseEntity<List<PagoDTO>> findAll() {
        return new ResponseEntity<>(pagoService.findAllDTO(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PagoDTO> create(@RequestBody PagoDTO dto) {
        return new ResponseEntity<>(pagoService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PagoDTO> update(@PathVariable Long id, @RequestBody PagoDTO dto) {
        PagoDTO updated = pagoService.update(id, dto);
        if(updated == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
}
