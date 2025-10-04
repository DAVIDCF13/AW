package pe.edu.upc.examenfinal.controllers;

import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.CarritoCompraDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.CarritoCompraService;

import java.util.List;

@RestController
@RequestMapping("/carrito")
@CrossOrigin
public class CarritoCompraController {

    private final CarritoCompraService carritoCompraService;

    public CarritoCompraController(CarritoCompraService carritoCompraService) {
        this.carritoCompraService = carritoCompraService;
    }

    @GetMapping
    public List<CarritoCompraDTO> findAll() {
        return carritoCompraService.findAll();
    }

    @PostMapping("/inserta")
    public CarritoCompraDTO create(@RequestBody CarritoCompraDTO dto) {
        return carritoCompraService.create(dto);
    }

    @PutMapping("/modifica/{id}")
    public CarritoCompraDTO update(@PathVariable Long id, @RequestBody CarritoCompraDTO dto) {
        return carritoCompraService.update(id, dto);
    }
}
