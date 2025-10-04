package pe.edu.upc.examenfinal.controllers;

import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.TransporteDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.TransporteService;

import java.util.List;

@RestController
@RequestMapping("/transporte")
@CrossOrigin
public class TransporteController {

    private final TransporteService transporteService;

    public TransporteController(TransporteService transporteService) {
        this.transporteService = transporteService;
    }

    @GetMapping
    public List<TransporteDTO> findAll() {
        return transporteService.findAllDTO();
    }

    @PostMapping("/inserta")
    public TransporteDTO create(@RequestBody TransporteDTO dto) {
        return transporteService.create(dto);
    }

    @PutMapping("/modifica/{id}")
    public TransporteDTO update(@PathVariable Long id, @RequestBody TransporteDTO dto) {
        return transporteService.update(id, dto);
    }
}