package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.PromocionDTO;
import pe.edu.upc.examenfinal.entities.Promocion;
import pe.edu.upc.examenfinal.servicesinterfaces.PromocionService;

import java.util.List;

@RestController
@RequestMapping("/promocion")
@CrossOrigin
public class PromocionController {
    private final PromocionService service;

    public PromocionController(PromocionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PromocionDTO>> findAllDTO() {
        List<PromocionDTO> lista = service.findAll().stream().map(p ->
                new PromocionDTO(
                        p.getId(),
                        p.getNombre(),
                        p.getDescuento(),
                        p.getPaqueteTuristico() != null ? p.getPaqueteTuristico().getId() : null,
                        p.getProductoLocal() != null ? p.getProductoLocal().getId() : null
                )
        ).toList();
        return ResponseEntity.ok(lista);
    }

    @PostMapping("/inserta")
    public ResponseEntity<PromocionDTO> create(@RequestBody PromocionDTO dto) {
        Promocion promo = new Promocion();
        promo.setNombre(dto.getNombre());
        promo.setDescuento(dto.getDescuento());
        // Relación con PaqueteTuristico y ProductoLocal se setea solo por ID si quieres
        // Por simplicidad aquí puedes buscar las entidades por ID si es necesario
        Promocion creado = service.create(promo);
        dto.setId(creado.getId());
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<PromocionDTO> update(@PathVariable Long id, @RequestBody PromocionDTO dto) {
        Promocion promo = new Promocion();
        promo.setNombre(dto.getNombre());
        promo.setDescuento(dto.getDescuento());
        Promocion actualizado = service.update(id, promo);
        dto.setId(actualizado.getId());
        return ResponseEntity.ok(dto);
    }
}
