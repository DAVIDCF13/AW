package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.ProductoLocalDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.ProductoLocalService;

import java.util.List;

@RestController
@RequestMapping("/productoLocal")
@CrossOrigin
public class ProductoLocalController {

    private final ProductoLocalService productoLocalService;

    public ProductoLocalController(ProductoLocalService productoLocalService) {
        this.productoLocalService = productoLocalService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoLocalDTO>> findAll() {
        return ResponseEntity.ok(productoLocalService.findAll());
    }

    @PostMapping("/inserta")
    public ResponseEntity<ProductoLocalDTO> create(@RequestBody ProductoLocalDTO dto) {
        return new ResponseEntity<>(productoLocalService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<ProductoLocalDTO> update(@PathVariable Long id, @RequestBody ProductoLocalDTO dto) {
        ProductoLocalDTO updated = productoLocalService.update(id, dto);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
}

