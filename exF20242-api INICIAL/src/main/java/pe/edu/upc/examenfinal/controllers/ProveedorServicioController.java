package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.ProveedorServicioDTO;
import pe.edu.upc.examenfinal.entities.ProductoLocal;
import pe.edu.upc.examenfinal.entities.ProveedorServicio;
import pe.edu.upc.examenfinal.servicesinterfaces.ProveedorServicioService;

import java.util.List;

@RestController
@RequestMapping("/proveedorServicio")
@CrossOrigin
public class ProveedorServicioController {
    private final ProveedorServicioService service;

    public ProveedorServicioController(ProveedorServicioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ProveedorServicioDTO>> findAllDTO() {
        List<ProveedorServicioDTO> lista = service.findAll().stream().map(p ->
                new ProveedorServicioDTO(
                        p.getId(),
                        p.getNombre(),
                        p.getContacto(),
                        p.getProductos().stream().map(ProductoLocal::getId).toList()
                )
        ).toList();
        return ResponseEntity.ok(lista);
    }

    @PostMapping("/inserta")
    public ResponseEntity<ProveedorServicioDTO> create(@RequestBody ProveedorServicioDTO dto) {
        ProveedorServicio proveedor = new ProveedorServicio();
        proveedor.setNombre(dto.getNombre());
        proveedor.setContacto(dto.getContacto());
        // Aquí podrías agregar lógica para setear los productos si ya existen
        ProveedorServicio creado = service.create(proveedor);
        // Mapear de nuevo a DTO
        dto.setId(creado.getId());
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<ProveedorServicioDTO> update(@PathVariable Long id, @RequestBody ProveedorServicioDTO dto) {
        ProveedorServicio proveedor = new ProveedorServicio();
        proveedor.setNombre(dto.getNombre());
        proveedor.setContacto(dto.getContacto());
        ProveedorServicio actualizado = service.update(id, proveedor);
        dto.setId(actualizado.getId());
        return ResponseEntity.ok(dto);
    }
}
